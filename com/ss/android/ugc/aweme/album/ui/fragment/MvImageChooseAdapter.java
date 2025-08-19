package com.ss.android.ugc.aweme.album.ui.fragment;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C0QMV;
import X.C0QQO;
import X.C0QUI;
import X.C0QXK;
import X.C0QXM;
import X.C0QXO;
import X.C0QXQ;
import X.C0QXS;
import X.C0QXV;
import X.C0QYL;
import X.C1775860wCj;
import X.C1776430wDe;
import X.C1898770zOy;
import X.C1G59;
import X.C2234501CQz;
import X.C2384081IEh;
import X.C2384091IEi;
import X.C418110GKw;
import X.C427150GiE;
import X.C515440K3f;
import X.C673410QMu;
import X.C673900QOr;
import X.C676110QXe;
import X.C676130QXg;
import X.C676150QXi;
import X.C676260QXt;
import X.C676810QZw;
import X.C677850Qbc;
import X.InterfaceC528970Ki4;
import X.InterfaceC676170QXk;
import Y.ACListenerS53S0100000_16;
import Y.ACallableS403S0100000_16;
import Y.AConsumerS275S0200000_16;
import Y.AOSubscribeS365S0200000_16;
import Y.AObjectS25S0000000_16;
import Y.AObjectS487S0100000_4;
import Y.AObjectS496S0100000_16;
import Y.ARunnableS153S0200000_16;
import Y.ARunnableS345S0100000_8;
import Y.ARunnableS352S0100000_16;
import Y.ARunnableS37S0101000_16;
import Y.ARunnableS37S0201000_16;
import Y.ARunnableS3S1500000_53;
import Y.ATListenerS250S0000000_16;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.SystemClock;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.IImageThumbFetch;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.performance.AlbumExecutors;
import com.ss.android.ugc.aweme.album.performance.AlbumPerfMonitor;
import com.ss.android.ugc.aweme.album.performance.ImageThumbnailMob;
import com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState;
import com.ss.android.ugc.aweme.album.settings.AlbumInflateViewOptimize;
import com.ss.android.ugc.aweme.album.settings.MaterialFollowupAlbumAbilityUnified;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedMobEventHelper;
import com.ss.android.ugc.aweme.album.utils.AlbumBitmapProcessors;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.album.utils.ImageRequestMobUtils;
import com.ss.android.ugc.aweme.album.utils.MediaModelObjectPool;
import com.ss.android.ugc.aweme.album.widget.FastScrollRecyclerView;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.AlbumImportConfig;
import com.ss.android.ugc.aweme.property.CusameLoopFillingSlotTemplate;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.template.EnableGenericTemplateSupportLivePhoto;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.com.ss.android.ugc.aweme.mediachoose.helper.EditMediaModel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public class MvImageChooseAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements C0QYL {
    public final SparseArray<String> A;
    public boolean B;
    public int C;
    public final int D;
    public final float E;
    public final int F;
    public final boolean G;
    public boolean H;
    public int H0;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public Runnable f8587J;
    public int K;
    public int[] L;
    public int L0;
    public boolean M;
    public Runnable N;

    /* renamed from: O, reason: collision with root package name */
    public C0QXK f8588O;
    public Tarot P;
    public int P0;
    public TarotV2 Q;
    public int R;
    public int S;
    public final ImageDecodeOptions T;
    public final C1776430wDe U;
    public int V;
    public final List<C0QUI> V0;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public long f8589X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f8590Y;
    public int Z;
    public int a = 12;
    public int b = 100;
    public int c = -1;
    public int d = -1;
    public boolean e;
    public AvAlbumModel f;
    public final Context g;
    public final Scene h;
    public final List<MyMediaModel> i;
    public int j;
    public final int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public C0QMV f8591m;
    public InterfaceC676170QXk n;
    public C0QXV o;
    public C0QUI p;
    public final IImageThumbFetch.Fetcher q;
    public boolean r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f8592t;
    public final HashSet<EditMediaModel> u;
    public final ArrayList<EditMediaModel> v;
    public int w;
    public RecyclerView x;
    public final List<MyMediaModel> y;
    public final CompositeDisposable z;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    public enum ClickFrom {
        SHOOT(2),
        PREVIEW(1),
        THUMBNAIL(0);

        public final int value;

        public int getValue() {
            return this.value;
        }

        ClickFrom(int i) {
            this.value = i;
        }
    }

    public final boolean LLLLLLZZ() {
        if (!this.H && !this.I && !this.M) {
            return false;
        }
        return true;
    }

    public final boolean LLLLLZIL() {
        if (this.f.g2 == AlbumItemIconMode.MODE_ICON_REPEAT.getValue()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (!this.H && !this.I && !this.M) {
            return ((ArrayList) this.y).size();
        }
        return ((ArrayList) this.y).size() + 1;
    }

    public final int LLLLLLLLLL() {
        int i = 0;
        for (int i2 = 0; i2 < ((ArrayList) this.i).size(); i2++) {
            if (!((MediaModel) ((ArrayList) this.i).get(i2)).isVideoType()) {
                i++;
            }
        }
        return i;
    }

    public final void LLLLZIL() {
        C0QXO c0qxo;
        MyMediaModel myMediaModel;
        RecyclerView recyclerView = this.x;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    if ((childViewHolder instanceof C0QXO) && (myMediaModel = (c0qxo = (C0QXO) childViewHolder).g) != null) {
                        c0qxo.j2(myMediaModel.isLivePhotoType());
                    }
                }
            }
        }
    }

    public void LLLLIL() {
        if (this.f.x2) {
            ImageThumbnailMob.LIZ.getClass();
            ImageThumbnailMob.LJ = false;
            if (this.f.v2) {
                if (!this.v.isEmpty()) {
                    Task.callInBackground(new ACallableS403S0100000_16(this, 1));
                }
            } else {
                if (this.u.isEmpty()) {
                    return;
                }
                Iterator it = new LinkedHashSet(this.u).iterator();
                while (it.hasNext()) {
                    EditMediaModel editMediaModel = (EditMediaModel) it.next();
                    int i = 0;
                    while (true) {
                        if (i < ((ArrayList) this.y).size()) {
                            MyMediaModel myMediaModel = (MyMediaModel) ((ArrayList) this.y).get(i);
                            if (TextUtils.equals(editMediaModel.getFileLocalUriPath(), myMediaModel.getFileLocalUriPath())) {
                                LLLLZLL(myMediaModel, -1, ClickFrom.THUMBNAIL);
                                this.u.remove(editMediaModel);
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
        }
    }

    public final int LLLLLLLLL() {
        int size;
        int i;
        if (this.l == -1 || this.x.getHeight() != this.P0) {
            int height = this.x.getHeight();
            this.P0 = height;
            int iCeil = ((int) Math.ceil(height / this.j)) * this.k;
            if (LLLLLLZZ() && iCeil > (i = this.k)) {
                iCeil -= i;
            }
            if (LLLLLLZZ()) {
                size = ((ArrayList) this.y).size();
            } else {
                size = ((ArrayList) this.y).size() - 1;
            }
            this.l = Math.min(size, iCeil) - 1;
        }
        return this.l;
    }

    public final void LLLLLZL() {
        int i = this.f.a;
        int i2 = 0;
        if (i != 49 && i != 61) {
            if (LLLLLLZZ()) {
                notifyItemChanged(0);
            } else {
                i2 = -1;
            }
            Iterator it = ((ArrayList) this.y).iterator();
            while (it.hasNext()) {
                MediaModel mediaModel = (MediaModel) it.next();
                i2++;
                Iterator it2 = ((ArrayList) this.i).iterator();
                while (it2.hasNext()) {
                    MediaModel mediaModel2 = (MediaModel) it2.next();
                    if (mediaModel != null && mediaModel2 != null) {
                        if (mediaModel.getFileLocalUriPath().equals(mediaModel2.getFileLocalUriPath())) {
                            if (this.u.isEmpty()) {
                                notifyItemChanged(i2, "payload_update_select_status");
                            } else {
                                notifyItemChanged(i2);
                            }
                        }
                    } else {
                        notifyItemChanged(i2);
                        return;
                    }
                }
            }
            return;
        }
        notifyItemRangeChanged(0, getItemCount(), "payload_update_select_status");
    }

    public final boolean LLLLLJIL(MediaModel mediaModel) {
        if (mediaModel.isVideoType() || !this.o.LJIILJJIL()) {
            if (mediaModel.isVideoType() && this.o.LJIILIIL()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.H && i == 0) {
            return 5;
        }
        if (this.I && i == 0) {
            return 6;
        }
        if (this.M && i == 0) {
            return 7;
        }
        return super.getItemViewType(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof C0QXO) {
            final C0QXO c0qxo = (C0QXO) viewHolder;
            if (c0qxo.p && c0qxo.r <= 0) {
                AlbumExecutors.LIZ().execute(new Runnable() { // from class: X.0QXW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int type = c0qxo.g.getType();
                        long j = c0qxo.q;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        String str = this.b.f.d;
                        C0QXO c0qxo2 = c0qxo;
                        C0QMR.LIZIZ(false, type, j, jUptimeMillis, c0qxo2.s, c0qxo2.f2029t, str, c0qxo2.getAdapterPosition());
                    }
                });
            }
        }
    }

    public final void LLLLJI(RecyclerView.ViewHolder viewHolder) {
        int i;
        if (viewHolder instanceof C676130QXg) {
            int i2 = this.R;
            if (i2 > 0) {
                i = this.S;
            } else {
                i2 = this.j;
                i = i2;
            }
            ARunnableS352S0100000_16 aRunnableS352S0100000_16 = new ARunnableS352S0100000_16(this, 1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewHolder.itemView, new RecyclerView.LayoutParams(i2, i));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder.itemView, new ACListenerS53S0100000_16(aRunnableS352S0100000_16, 34));
        }
    }

    public final boolean LLLLLLL(MyMediaModel myMediaModel) {
        if (!myMediaModel.isVideoType() && !this.o.LJII()) {
            if (((ArrayList) this.i).size() >= this.b) {
                return true;
            }
            return false;
        }
        if (((ArrayList) this.i).size() >= this.a) {
            return true;
        }
        return false;
    }

    public final void LLLZ(MyMediaModel myMediaModel) {
        if (myMediaModel != null) {
            Tarot tarot = this.P;
            if (tarot != null) {
                tarot.LJI(Uri.parse(myMediaModel.getFileLocalUriPath()));
            } else {
                TarotV2 tarotV2 = this.Q;
                if (tarotV2 != null) {
                    tarotV2.LJI(Uri.parse(myMediaModel.getFileLocalUriPath()));
                }
            }
            ((ArrayList) this.i).remove(myMediaModel);
            LLLLLZL();
        }
    }

    public final void LLLLLILLIL(boolean z) {
        boolean z2 = this.r;
        if (z2 == z) {
            return;
        }
        if (z2 != z) {
            Iterator it = ((ArrayList) this.i).iterator();
            while (it.hasNext()) {
                MyMediaModel myMediaModel = (MyMediaModel) it.next();
                if (myMediaModel != null) {
                    myMediaModel.b = -1;
                }
            }
            Iterator it2 = ((ArrayList) this.y).iterator();
            while (it2.hasNext()) {
                MyMediaModel myMediaModel2 = (MyMediaModel) it2.next();
                if (myMediaModel2 != null) {
                    myMediaModel2.b = -1;
                }
            }
        }
        this.r = z;
        if (!Lists.isEmpty(this.i)) {
            ((ArrayList) this.i).clear();
            C0QXV c0qxv = this.o;
            if (c0qxv != null) {
                c0qxv.LJIIJJI(null, this.i, null);
            }
        }
        notifyItemRangeChanged(0, getItemCount(), "payload_update_select_status");
    }

    public final boolean LLLLLJLJLL(MyMediaModel myMediaModel) {
        C0QXV c0qxv;
        AvAlbumModel avAlbumModel = this.f;
        if (avAlbumModel.c5 && (ExtensionKt.LJIIIIZZ(avAlbumModel.a) || ExtensionKt.LIZLLL(this.f.a))) {
            return true;
        }
        if ((!C0QQO.LIZLLL(Integer.valueOf(this.f.a)) && !ExtensionKt.LJIIIIZZ(this.f.a) && !ExtensionKt.LIZLLL(this.f.a)) || (c0qxv = this.o) == null) {
            return true;
        }
        return c0qxv.LIZIZ(myMediaModel);
    }

    public final void LLLLZLLIL(AvAlbumModel avAlbumModel) {
        this.f = avAlbumModel;
        this.a = avAlbumModel.M;
        this.c = avAlbumModel.W;
        this.d = avAlbumModel.f8566O;
        this.b = avAlbumModel.Q;
        ArrayList arrayList = new ArrayList();
        ArrayList<EditMediaModel> arrayList2 = avAlbumModel.u2;
        ArrayList<String> arrayList3 = avAlbumModel.p2;
        if (!C676810QZw.LIZ(arrayList2)) {
            arrayList.addAll(arrayList2);
        } else if (!C676810QZw.LIZ(arrayList3)) {
            Iterator<String> it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList.add(new EditMediaModel(it.next()));
            }
        }
        if (!C676810QZw.LIZ(arrayList)) {
            this.u.addAll(arrayList);
            this.v.addAll(arrayList);
        }
        this.f8588O = new C0QXK(this.g, this.h, avAlbumModel, this.v, this.y, new C0QXM(this));
    }

    public final void LLLLZLLLI(List<MyMediaModel> list) {
        if (list.size() == ((ArrayList) this.y).size()) {
            return;
        }
        Observable observableCreate = Observable.create(new AOSubscribeS365S0200000_16(this, list, 1));
        if (((ArrayList) this.y).size() != 0) {
            observableCreate = observableCreate.subscribeOn(Schedulers.from(ThreadPoolHelper.getIOExecutor())).observeOn(AndroidSchedulers.mainThread());
        }
        this.z.add(observableCreate.subscribe(new AConsumerS275S0200000_16(this, list, 0), new Consumer() { // from class: X.01zU
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                Throwable throwable = (Throwable) obj;
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                EnsureManager.ensureNotReachHere(throwable, "From MvImageChooseAdapter.setPageLoadData");
            }
        }));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        if (viewHolder instanceof C0QXO) {
            C0QXO c0qxo = (C0QXO) viewHolder;
            if (c0qxo.p) {
                if (this.x instanceof FastScrollRecyclerView) {
                    float fAbs = Math.abs(((FastScrollRecyclerView) r1).getVelocityY() / this.F);
                    if (this.x.getScrollState() == 2 && fAbs > this.E) {
                        c0qxo.p = false;
                    } else {
                        c0qxo.q = SystemClock.uptimeMillis();
                        c0qxo.s = this.x.getScrollState();
                        c0qxo.f2029t = fAbs;
                    }
                }
            }
        }
        if (this.e) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            int i = this.j;
            layoutParams.width = i;
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewHolder.itemView, layoutParams);
        }
    }

    public final void setData(List<MyMediaModel> list) {
        ((ArrayList) this.y).clear();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == null) {
                new AObjectS25S0000000_16(0);
            } else {
                list.get(i).a = i;
                if (!this.f.x2 && this.u.contains(list.get(i).getFileLocalUriPath())) {
                    list.get(i).b = -1;
                }
                ((ArrayList) this.y).add(list.get(i));
            }
        }
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MvImageChooseAdapter setData mAllDataList ");
        sb.append(((ArrayList) this.y).size());
        C1G59.LIZLLL(c418110GKw, "MediaRepoManager", StringBuilderCache.release(sb));
        notifyDataSetChanged();
        LLLLIL();
    }

    @Override // X.C0QYL
    public final CharSequence LJIIL(int i) {
        MediaModel mediaModel;
        if (i < 0 || i >= ((ArrayList) this.y).size() || (mediaModel = (MediaModel) ((ArrayList) this.y).get(i)) == null) {
            return "";
        }
        Context context = this.g;
        long modify = mediaModel.getModify() * 1000;
        int i2 = C676110QXe.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(modify);
        boolean z = true;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        int i6 = C676110QXe.LIZ;
        if (i3 == i6 && i4 == C676110QXe.LIZIZ && i5 == C676110QXe.LIZJ) {
            return "今天";
        }
        if (i3 == C676110QXe.LIZLLL && i4 == C676110QXe.LJ && i5 == C676110QXe.LJFF) {
            return "昨天";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (modify <= jCurrentTimeMillis && modify > jCurrentTimeMillis - 518400000) {
            switch (calendar.get(7)) {
            }
            return "";
        }
        if (i3 != i6) {
            z = false;
        }
        if (z) {
            String str = new SimpleDateFormat("M月d日", Locale.CHINA).format(calendar.getTime());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = new SimpleDateFormat("yyyy年M月d日", Locale.CHINA).format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final void LLLLL(RecyclerView.ViewHolder viewHolder) {
        int i;
        float f;
        Creation creation;
        if (viewHolder instanceof C673900QOr) {
            int i2 = this.R;
            if (i2 > 0) {
                i = this.S;
            } else {
                i2 = this.j;
                i = i2;
            }
            C0QXV c0qxv = this.o;
            if (c0qxv != null && c0qxv.LJIIL() && this.f.a != 55) {
                int i3 = this.K;
                if (i3 != 0) {
                    ((C673900QOr) viewHolder).a.setImageResource(i3);
                } else {
                    ((C673900QOr) viewHolder).a.setImageResource(R.drawable.__res_0x7f080403);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewHolder.itemView, new RecyclerView.LayoutParams(i2, i));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder.itemView, new ACListenerS53S0100000_16(null, 35));
            }
            ShortVideoContext shortVideoContext = this.f.b;
            if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && creation.getAlbum() != null && this.f.b.U6.getAlbum().getCustomCellConfig() != null && !TextUtils.isEmpty(this.f.b.U6.getAlbum().getCustomCellConfig().getCustomCellImageUrl())) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(this.f.b.U6.getAlbum().getCustomCellConfig().getCustomCellImageUrl(), options);
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = options.outWidth / i2;
                ((C673900QOr) viewHolder).a.setImageBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(this.f.b.U6.getAlbum().getCustomCellConfig().getCustomCellImageUrl(), options2));
            } else {
                int i4 = this.K;
                if (i4 != 0) {
                    ((C673900QOr) viewHolder).a.setImageResource(i4);
                } else {
                    ((C673900QOr) viewHolder).a.setImageResource(R.drawable.__res_0x7f080402);
                }
            }
            if (this.f.a == 49) {
                C673900QOr c673900QOr = (C673900QOr) viewHolder;
                if (this.o.LIZ()) {
                    f = 0.5f;
                } else {
                    f = 1.0f;
                }
                if (c673900QOr.a.getAlpha() != f) {
                    c673900QOr.a.setAlpha(f);
                }
            }
            Runnable runnable = new Runnable() { // from class: X.0QXX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (C13384055n.LIZIZ(this.a.x, 300L)) {
                        return;
                    }
                    MvImageChooseAdapter mvImageChooseAdapter = this.a;
                    if (mvImageChooseAdapter.f.a == 49 && mvImageChooseAdapter.o.LIZ()) {
                        MvImageChooseAdapter mvImageChooseAdapter2 = this.a;
                        Context context = mvImageChooseAdapter2.g;
                        CreativeStyleToastFactory.LIZJ(context, AlbumExtensionKt.LJIIIIZZ(context, mvImageChooseAdapter2.f));
                        return;
                    }
                    this.a.f8587J.run();
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewHolder.itemView, new RecyclerView.LayoutParams(i2, i));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder.itemView, new ACListenerS53S0100000_16(runnable, 35));
        }
    }

    public final String LLLLLL(MyMediaModel myMediaModel) {
        String str;
        String strRelease;
        String str2;
        System.currentTimeMillis();
        if (myMediaModel.getType() != 1) {
            str = this.A.get(R.string.__res_0x7f1123aa);
        } else {
            str = this.A.get(R.string.__res_0x7f1123a8);
        }
        String str3 = str;
        if (str3.equals(this.A.get(R.string.__res_0x7f1123aa))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.A.get(R.string.__res_0x7f1123ae));
            int iRound = Math.round((myMediaModel.getDuration() * 1.0f) / 1000.0f);
            int i = iRound % 60;
            int i2 = iRound / 60;
            int i3 = i2 / 60;
            int i4 = i2 % 60;
            if (i4 == 0) {
                Locale locale = Locale.CHINA;
                String str4 = this.A.get(R.string.__res_0x7f112399);
                Objects.requireNonNull(str4);
                str2 = String.format(locale, str4, Integer.valueOf(i));
            } else if (i3 == 0) {
                Locale locale2 = Locale.CHINA;
                String str5 = this.A.get(R.string.__res_0x7f112384);
                Objects.requireNonNull(str5);
                str2 = String.format(locale2, str5, Integer.valueOf(i4), Integer.valueOf(i));
            } else {
                Locale locale3 = Locale.CHINA;
                String str6 = this.A.get(R.string.__res_0x7f112380);
                Objects.requireNonNull(str6);
                str2 = String.format(locale3, str6, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i));
            }
            sb.append(str2);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.A.get(R.string.__res_0x7f1123a7));
        long date = myMediaModel.getDate() * 1000;
        int i5 = C676110QXe.LIZ;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(date);
        sb2.append(new SimpleDateFormat("yyyy年MM月dd日HH时mm分", Locale.CHINA).format(calendar.getTime()));
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str3);
        sb3.append(", ");
        sb3.append(strRelease);
        sb3.append(", ");
        sb3.append(strRelease2);
        return StringBuilderCache.release(sb3);
    }

    public final View LLLLLZ(int i, ViewGroup viewGroup) {
        if (!Boolean.valueOf(((Boolean) AlbumInflateViewOptimize.LIZ.getValue()).booleanValue()).booleanValue()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.g), i, viewGroup, false);
        }
        View viewLIZIZ = C2234501CQz.LIZIZ(this.g, i, viewGroup, false, -1);
        if (viewLIZIZ != null) {
            return viewLIZIZ;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.g), i, viewGroup, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        if (getItemViewType(i) == 5) {
            LLLLL(viewHolder);
            return;
        }
        if (getItemViewType(i) == 6) {
            if (!(viewHolder instanceof C676150QXi)) {
                return;
            }
            int i3 = this.R;
            if (i3 > 0) {
                i2 = this.S;
            } else {
                i3 = this.j;
                i2 = i3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewHolder.itemView, new RecyclerView.LayoutParams(i3, i2));
            return;
        }
        if (getItemViewType(i) == 7) {
            LLLLJI(viewHolder);
        } else {
            LLLLZ((C0QXO) viewHolder, i, false);
        }
    }

    public final void LLLLLLJ(DiffUtil.DiffResult diffResult, List<MyMediaModel> list) {
        final boolean z;
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MvImageChooseAdapter dispatchUpdates mAllDataList ");
        sb.append(((ArrayList) this.y).size());
        sb.append(", newMediaModelList ");
        sb.append(list.size());
        C1G59.LIZLLL(c418110GKw, "MediaRepoManager", StringBuilderCache.release(sb));
        final RecyclerView recyclerView = this.x;
        if (!this.H && !this.I && !this.M) {
            z = false;
        } else {
            z = true;
        }
        diffResult.dispatchUpdatesTo(new ListUpdateCallback(this, recyclerView, z) { // from class: X.0QXc
            public final MvImageChooseAdapter a;
            public final RecyclerView b;
            public final boolean c;

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onRemoved(int i, int i2) {
                if (this.c) {
                    i++;
                }
                this.a.notifyItemRangeRemoved(i, i2);
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onInserted(int i, int i2) {
                int i3;
                if (this.c) {
                    i3 = i + 1;
                } else {
                    i3 = i;
                }
                this.a.notifyItemRangeInserted(i3, i2);
                if (i == 0) {
                    this.b.scrollToPosition(i3);
                }
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onMoved(int i, int i2) {
                if (this.c) {
                    this.a.notifyItemMoved(i + 1, i2 + 1);
                } else {
                    this.a.notifyItemMoved(i, i2);
                }
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onChanged(int i, int i2, Object obj) {
                if (this.c) {
                    i++;
                }
                this.a.notifyItemRangeChanged(i, i2, obj);
            }

            {
                Intrinsics.checkNotNullParameter(this, "adapter");
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                this.a = this;
                this.b = recyclerView;
                this.c = z;
            }
        });
        ((ArrayList) this.y).clear();
        ((ArrayList) this.y).addAll(list);
        new AObjectS487S0100000_4(list, 1);
        if (((ArrayList) this.y).size() == 0) {
            ImageThumbnailMob imageThumbnailMob = ImageThumbnailMob.LIZ;
            AvAlbumModel avAlbumModel = this.f;
            imageThumbnailMob.getClass();
            ImageThumbnailMob.LIZJ(avAlbumModel);
            AvAlbumModel avAlbumModel2 = this.f;
            if (ImageThumbnailMob.LJ) {
                AVPerformance.a.end(new AlbumPerfMonitor(avAlbumModel2), "MvImageChooseAdapter#dispatchUpdates");
            }
        }
        LLLLIL();
    }

    public final void LLLZI(MyMediaModel myMediaModel, int i) {
        int i2 = myMediaModel.b;
        myMediaModel.b = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < ((ArrayList) this.i).size(); i4++) {
            MyMediaModel myMediaModel2 = (MyMediaModel) ((ArrayList) this.i).get(i4);
            if (TextUtils.equals(myMediaModel2.LIZIZ(), myMediaModel.LIZIZ())) {
                i3 = i4;
            }
            int i5 = myMediaModel2.b;
            if (i5 > i2) {
                myMediaModel2.b = i5 - 1;
            }
        }
        if (i3 >= 0) {
            ((ArrayList) this.i).remove(i3);
        }
        if (i != -1) {
            if (((ArrayList) this.i).size() + 1 != this.a && !C0QQO.LIZLLL(Integer.valueOf(this.f.a))) {
                if (i >= 0) {
                    notifyItemChanged(i, "payload_update_select_status");
                    if (LLLLLLZZ()) {
                        notifyItemChanged(0);
                    }
                }
                Iterator it = ((ArrayList) this.i).iterator();
                while (it.hasNext()) {
                    notifyItemChanged(((MyMediaModel) it.next()).a, "payload_update_select_status");
                }
            } else {
                notifyItemRangeChanged(0, getItemCount(), "payload_update_select_status");
            }
        } else {
            notifyItemChanged(myMediaModel.a);
            LLLLLZL();
        }
        C0QXV c0qxv = this.o;
        if (c0qxv != null) {
            c0qxv.LJIIJJI(null, this.i, ClickFrom.THUMBNAIL);
            this.o.LJI(myMediaModel, false);
        }
        Tarot tarot = this.P;
        if (tarot != null) {
            tarot.LJI(Uri.parse(myMediaModel.getFileLocalUriPath()));
            return;
        }
        TarotV2 tarotV2 = this.Q;
        if (tarotV2 == null) {
            return;
        }
        tarotV2.LJI(Uri.parse(myMediaModel.getFileLocalUriPath()));
    }

    public final void LLLLLIL(final C0QXO c0qxo, final int i) {
        String str;
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource;
        MyMediaModel myMediaModel = c0qxo.g;
        ViewGroup.LayoutParams layoutParams = c0qxo.itemView.getLayoutParams();
        layoutParams.width = this.R;
        layoutParams.height = this.S;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0qxo.itemView, layoutParams);
        if (myMediaModel.isVideoType()) {
            str = "video/";
        } else {
            str = "image/";
        }
        ImagePipelineFactory.getInstance().setNewLocalVideoThumbnailOptEnabled(true);
        ResizeOptions resizeOptionsLIZIZ = C673410QMu.LIZIZ(myMediaModel.getWidth(), myMediaModel.getHeight(), myMediaModel.isVideoType());
        if (FileUtils.LIZ(myMediaModel.getEditedFileLocalUriPath())) {
            String path = myMediaModel.getEditedFileLocalUriPath();
            Intrinsics.checkNotNullParameter(path, "path");
            imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.fromFile(C1898770zOy.LIZ(path, false)));
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptionsLIZIZ);
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(this.T);
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(this.U);
            imageRequestBuilderNewBuilderWithSource.setRequestPriority(Priority.IMMEDIATE);
            imageRequestBuilderNewBuilderWithSource.setMimeType(str);
        } else {
            imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(FileAdapterUtils.LJII(myMediaModel.getFileLocalUriPath()));
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptionsLIZIZ);
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("tools_fresco_disk_cache");
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(this.T);
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(this.U);
            imageRequestBuilderNewBuilderWithSource.enableResizedImageDiskCache(true);
            imageRequestBuilderNewBuilderWithSource.setLocalThumbnailPreviewsEnabled(true);
            imageRequestBuilderNewBuilderWithSource.setLoadThumbnailOnly(this.G);
            imageRequestBuilderNewBuilderWithSource.setRequestPriority(Priority.IMMEDIATE);
            imageRequestBuilderNewBuilderWithSource.setMimeType(str);
        }
        if (myMediaModel.getRotateDegree() > 0 && !TextUtils.isEmpty(myMediaModel.getMimeType()) && AlbumImportConfig.LIZ().contains(myMediaModel.getMimeType())) {
            imageRequestBuilderNewBuilderWithSource.setRotationOptions(RotationOptions.forceRotation(0));
            Postprocessor postprocessor = (Postprocessor) ((Map) AlbumBitmapProcessors.TopBottomBlackProcessors.LJ.getValue()).get(Integer.valueOf(myMediaModel.getRotateDegree()));
            if (postprocessor == null) {
                postprocessor = AlbumBitmapProcessors.TopBottomBlackProcessors.LIZ;
            }
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(postprocessor);
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(c0qxo.a.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
        pipelineDraweeControllerBuilder.setImageOriginListener(new ImageOriginListener() { // from class: X.0QXh
            @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
            public final void onImageLoaded(String str2, int i2, boolean z) {
                String strRelease;
                MvImageChooseAdapter mvImageChooseAdapter = this.LIZ;
                C0QXO c0qxo2 = c0qxo;
                mvImageChooseAdapter.getClass();
                switch (i2) {
                    case 1:
                        strRelease = "UNKNOWN";
                        break;
                    case 2:
                        strRelease = "NETWORK";
                        break;
                    case 3:
                        strRelease = "DISK";
                        break;
                    case 4:
                        strRelease = "MEMORY_ENCODED";
                        break;
                    case 5:
                        strRelease = "MEMORY_BITMAP";
                        break;
                    case 6:
                        strRelease = "LOCAL";
                        break;
                    default:
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("default");
                        sb.append(i2);
                        strRelease = StringBuilderCache.release(sb);
                        break;
                }
                c0qxo2.v = strRelease;
                if (i2 == 5) {
                    mvImageChooseAdapter.Z++;
                }
            }
        });
        pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0QXm
            public long LIZ;

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str2, Throwable th) {
                this.LIZLLL.LLLLZI(c0qxo, i, System.currentTimeMillis() - this.LIZ, c0qxo.v, false);
                C1G59.LJIIIIZZ(C418110GKw.LIZIZ, "buildImageRequest", th);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onSubmit(String str2, Object obj) {
                super.onSubmit(str2, obj);
                MvImageChooseAdapter mvImageChooseAdapter = this.LIZLLL;
                if (mvImageChooseAdapter.f8589X == 0) {
                    mvImageChooseAdapter.f8589X = System.currentTimeMillis();
                }
                this.LIZ = System.currentTimeMillis();
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                this.LIZLLL.LLLLZI(c0qxo, i, System.currentTimeMillis() - this.LIZ, c0qxo.v, true);
            }
        });
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
        c0qxo.a.setActualImageScaleType(ScaleType.CENTER_CROP);
        c0qxo.a.setController(abstractDraweeControllerBuild);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0100  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(android.view.ViewGroup r10, int r11) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    public final void LLLLLLLZIL(final MyMediaModel myMediaModel, final int i, final ClickFrom clickFrom) {
        if (CusameLoopFillingSlotTemplate.LIZ(this.f.z) && this.o.LIZJ(myMediaModel) && !myMediaModel.isVideoType()) {
            TimonTransmit.android_view_View_postDelayed(this.x, new Runnable() { // from class: X.0QXf
                @Override // java.lang.Runnable
                public final void run() {
                    MvImageChooseAdapter mvImageChooseAdapter = this.a;
                    MyMediaModel myMediaModel2 = myMediaModel;
                    int i2 = i;
                    MvImageChooseAdapter.ClickFrom clickFrom2 = clickFrom;
                    if (!mvImageChooseAdapter.o.LIZ()) {
                        mvImageChooseAdapter.LLLLLLZ(myMediaModel2, i2, clickFrom2);
                    }
                }
            }, 10L);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        int i2;
        if (getItemViewType(i) == 5) {
            list.isEmpty();
            LLLLL(viewHolder);
            return;
        }
        if (getItemViewType(i) == 6) {
            if (!(viewHolder instanceof C676150QXi)) {
                return;
            }
            int i3 = this.R;
            if (i3 > 0) {
                i2 = this.S;
            } else {
                i3 = this.j;
                i2 = i3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewHolder.itemView, new RecyclerView.LayoutParams(i3, i2));
            return;
        }
        if (getItemViewType(i) == 7) {
            LLLLJI(viewHolder);
        } else {
            LLLLZ((C0QXO) viewHolder, i, !list.isEmpty());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLZLL(com.ss.android.ugc.aweme.album.model.MyMediaModel r9, int r10, com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter.ClickFrom r11) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter.LLLLZLL(com.ss.android.ugc.aweme.album.model.MyMediaModel, int, com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter$ClickFrom):void");
    }

    public final void LLLLLLZ(final MyMediaModel myMediaModel, final int i, final ClickFrom clickFrom) {
        if (!this.B || LLLLLJIL(myMediaModel)) {
            return;
        }
        if (myMediaModel.b >= 0 && !LLLLLZIL()) {
            Tarot tarot = this.P;
            if (tarot != null) {
                tarot.LJI(Uri.parse(myMediaModel.getFileLocalUriPath()));
            }
            TarotV2 tarotV2 = this.Q;
            if (tarotV2 != null) {
                tarotV2.LJI(Uri.parse(myMediaModel.getFileLocalUriPath()));
            }
            LLLZI(myMediaModel, i);
            myMediaModel.isVideoType();
            VideoImageMixedMobEventHelper.LIZIZ(Boolean.FALSE, "click_checkbox", this.f);
            AvAlbumModel avAlbumModel = this.f;
            if (avAlbumModel != null && avAlbumModel.a == 39) {
                VideoImageMixedMobEventHelper.LIZJ(this.f.b, LLLLLLLLLL());
                return;
            }
            return;
        }
        if (this.f.a == 50) {
            if (myMediaModel.isVideoType()) {
                if (this.o.LJIILL() && this.c > 0) {
                    Context context = this.g;
                    CreativeStyleToastFactory.LIZJ(context, String.format(context.getString(R.string.__res_0x7f11223c), Integer.valueOf(this.c)));
                    return;
                } else if (this.f.w && this.o.LJFF()) {
                    Context context2 = this.g;
                    CreativeStyleToastFactory.LIZJ(context2, context2.getString(R.string.__res_0x7f11223d));
                    return;
                }
            } else if (this.o.LIZLLL() && this.d > 0) {
                Context context3 = this.g;
                CreativeStyleToastFactory.LIZJ(context3, String.format(context3.getString(R.string.__res_0x7f11223a), Integer.valueOf(this.d)));
                return;
            } else if (this.f.w && this.o.LJII()) {
                Context context4 = this.g;
                CreativeStyleToastFactory.LIZJ(context4, context4.getString(R.string.__res_0x7f11223d));
                return;
            }
        } else if (!myMediaModel.isVideoType() && !this.o.LJII()) {
            if (this.o.LJIIIIZZ()) {
                AvAlbumModel avAlbumModel2 = this.f;
                String str = avAlbumModel2.R;
                C676260QXt c676260QXt = new C676260QXt(avAlbumModel2.S, avAlbumModel2.T, avAlbumModel2.U);
                if (str == null) {
                    Context context5 = this.g;
                    C677850Qbc c677850Qbc = new C677850Qbc();
                    c677850Qbc.LIZ.LIZ = String.format(this.g.getString(R.string.__res_0x7f112239), Integer.valueOf(this.b));
                    c677850Qbc.LIZ.LIZJ = c676260QXt;
                    CreativeStyleToastFactory.LIZ(context5, c677850Qbc).show();
                    return;
                }
                Context context6 = this.g;
                C677850Qbc c677850Qbc2 = new C677850Qbc();
                c677850Qbc2.LIZ.LIZ = String.format(str, Integer.valueOf(this.b));
                c677850Qbc2.LIZ.LIZJ = c676260QXt;
                CreativeStyleToastFactory.LIZ(context6, c677850Qbc2).show();
                return;
            }
        } else if (!myMediaModel.isVideoType() && this.d > 0) {
            if (this.o.LIZLLL()) {
                Context context7 = this.g;
                CreativeStyleToastFactory.LIZJ(context7, String.format(context7.getString(R.string.__res_0x7f11223a), Integer.valueOf(this.d)));
                return;
            } else if (this.o.LIZ()) {
                Context context8 = this.g;
                CreativeStyleToastFactory.LIZJ(context8, String.format(context8.getString(R.string.__res_0x7f112239), Integer.valueOf(this.b)));
                return;
            }
        } else if (myMediaModel.isVideoType() && this.c > 0) {
            if (this.o.LJIILL()) {
                Context context9 = this.g;
                CreativeStyleToastFactory.LIZJ(context9, String.format(context9.getString(R.string.__res_0x7f11223c), Integer.valueOf(this.c)));
                return;
            } else if (this.o.LIZ()) {
                Context context10 = this.g;
                CreativeStyleToastFactory.LIZJ(context10, String.format(context10.getString(R.string.__res_0x7f112239), Integer.valueOf(this.b)));
                return;
            }
        } else if (this.o.LIZ()) {
            if (myMediaModel.isVideoType() && !this.o.LJII()) {
                if (!this.o.LJIIIIZZ()) {
                    Context context11 = this.g;
                    CreativeStyleToastFactory.LIZJ(context11, context11.getString(R.string.__res_0x7f11223b));
                } else {
                    Context context12 = this.g;
                    CreativeStyleToastFactory.LIZJ(context12, String.format(context12.getString(R.string.__res_0x7f112239), Integer.valueOf(this.b)));
                }
            } else if (!myMediaModel.isVideoType() && this.d > 0) {
                if (this.o.LIZLLL()) {
                    Context context13 = this.g;
                    CreativeStyleToastFactory.LIZJ(context13, String.format(context13.getString(R.string.__res_0x7f112239), Integer.valueOf(this.d)));
                    return;
                }
            } else if (myMediaModel.isVideoType() && this.c > 0) {
                if (this.o.LJIILL()) {
                    Context context14 = this.g;
                    CreativeStyleToastFactory.LIZJ(context14, String.format(context14.getString(R.string.__res_0x7f112239), Integer.valueOf(this.c)));
                    return;
                }
            } else {
                Context context15 = this.g;
                CreativeStyleToastFactory.LIZJ(context15, AlbumExtensionKt.LJIIIIZZ(context15, this.f));
            }
            if (myMediaModel.isVideoType()) {
                AvAlbumMobUtilsKt.LJJIJL(myMediaModel, false);
                return;
            }
            return;
        }
        if (CusameLoopFillingSlotTemplate.LIZ(this.f.z) && !this.o.LIZJ(myMediaModel)) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f111ff1, this.g);
        } else {
            this.o.LJ(myMediaModel, new InterfaceC528970Ki4() { // from class: X.0QXP
                @Override // X.InterfaceC528970Ki4
                public final void onFailure() {
                }

                @Override // X.InterfaceC528970Ki4
                public final void LIZ(VEUtils.VEVideoFileInfo vEVideoFileInfo) {
                    RecyclerView recyclerView;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                    if (EnableTarotV2.LIZ()) {
                        MvImageChooseAdapter mvImageChooseAdapter = this.LIZLLL;
                        mvImageChooseAdapter.Q = C0QZ8.LIZLLL(mvImageChooseAdapter.f.i);
                    } else {
                        MvImageChooseAdapter mvImageChooseAdapter2 = this.LIZLLL;
                        if (mvImageChooseAdapter2.P == null) {
                            mvImageChooseAdapter2.P = Tarot.LJIIIIZZ.LIZ(mvImageChooseAdapter2.g, mvImageChooseAdapter2.f.i);
                        }
                    }
                    MvImageChooseAdapter mvImageChooseAdapter3 = this.LIZLLL;
                    Tarot tarot2 = mvImageChooseAdapter3.P;
                    int i2 = 2;
                    if (tarot2 != null) {
                        Uri uri = Uri.parse(myMediaModel.getFileLocalUriPath());
                        if (!myMediaModel.isVideoType()) {
                            i2 = 1;
                        }
                        tarot2.LIZ(i2, uri);
                    } else {
                        TarotV2 tarotV22 = mvImageChooseAdapter3.Q;
                        if (tarotV22 != null) {
                            Uri uri2 = Uri.parse(myMediaModel.getFileLocalUriPath());
                            if (!myMediaModel.isVideoType()) {
                                i2 = 1;
                            }
                            tarotV22.LIZ(i2, uri2);
                        }
                    }
                    if (CusameLoopFillingSlotTemplate.LIZ(this.LIZLLL.f.z) && this.LIZLLL.o.LIZ()) {
                        return;
                    }
                    this.LIZLLL.LLLLZLL(myMediaModel, i, clickFrom);
                    if (!this.LIZLLL.LLLLLLL(myMediaModel) && (recyclerView = this.LIZLLL.x) != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof C0QXO)) {
                        C0QXO c0qxo = (C0QXO) viewHolderFindViewHolderForAdapterPosition;
                        String strH2 = c0qxo.h2(c0qxo.b.getContentDescription(), myMediaModel, true);
                        if (!TextUtils.isEmpty(strH2)) {
                            C1473905j4.LIZ(c0qxo.d, strH2);
                        }
                    }
                }
            });
        }
    }

    public final void LLLLZ(final C0QXO c0qxo, final int i, boolean z) {
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        final boolean z4;
        float f;
        int i4;
        float f2;
        boolean z5;
        int i5;
        long j;
        String str;
        VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ;
        boolean z6;
        int i6;
        System.currentTimeMillis();
        if (i == 0) {
            PerfStepMonitor.LIZ.step("creative_tools_pref_path_album_first_frame", "adapter_on_bind_first_start", null);
        }
        if (LLLLLLZZ()) {
            i2 = i - 1;
        } else {
            i2 = i;
        }
        final MyMediaModel myMediaModel = (MyMediaModel) ((ArrayList) this.y).get(i2);
        if (myMediaModel == null) {
            return;
        }
        myMediaModel.a = i;
        c0qxo.g = myMediaModel;
        c0qxo.u = this.f8592t;
        if (i % this.D == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        c0qxo.p = z2;
        c0qxo.q = 0L;
        c0qxo.r = 0L;
        c0qxo.f2029t = 0.0f;
        c0qxo.s = 0;
        FrameLayout frameLayout = c0qxo.d;
        if (!this.r && !AlbumExtensionKt.LIZJ(this.f)) {
            i3 = 8;
        } else {
            i3 = 0;
        }
        frameLayout.setVisibility(i3);
        String strLLLLLL = myMediaModel.n;
        if (TextUtils.isEmpty(strLLLLLL)) {
            if (!MediaModelObjectPool.e) {
                strLLLLLL = "";
            } else {
                strLLLLLL = LLLLLL(myMediaModel);
            }
        }
        SmartImageView smartImageView = c0qxo.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLLLLLL);
        sb.append(", ");
        sb.append(this.A.get(R.string.__res_0x7f1104f5));
        smartImageView.setContentDescription(StringBuilderCache.release(sb));
        TextView textView = c0qxo.b;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLLLLLL);
        sb2.append(", ");
        sb2.append(this.A.get(R.string.__res_0x7f1123ab));
        textView.setContentDescription(StringBuilderCache.release(sb2));
        Iterator<EditMediaModel> it = this.u.iterator();
        while (true) {
            if (it.hasNext()) {
                if (TextUtils.equals(it.next().getFileLocalUriPath(), myMediaModel.getFileLocalUriPath())) {
                    z3 = true;
                    break;
                }
            } else {
                z3 = false;
                break;
            }
        }
        if (!this.f.x2 && z3) {
            c0qxo.h.LIZIZ(0);
            String str2 = this.f.y2;
            if (!TextUtils.isEmpty(str2)) {
                ((TextView) c0qxo.h.LIZ()).setText(str2);
            }
        } else {
            c0qxo.h.LIZIZ(8);
        }
        if (!LLLLLZIL() ? c0qxo.g.b >= 0 : c0qxo.g.g > 0) {
            z4 = true;
            if (c0qxo.g.b < 0) {
                Iterator it2 = ((ArrayList) this.i).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    MyMediaModel myMediaModel2 = (MyMediaModel) it2.next();
                    if (c0qxo.g.getId() == myMediaModel2.getId()) {
                        c0qxo.g.b = myMediaModel2.b;
                        break;
                    }
                }
            }
        } else {
            z4 = false;
        }
        AvAlbumModel avAlbumModel = this.f;
        if (avAlbumModel.H) {
            c0qxo.o = avAlbumModel.g2;
        }
        new Function0() { // from class: X.0QXR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                MvImageChooseAdapter mvImageChooseAdapter = this.a;
                final C0QXO c0qxo2 = c0qxo;
                boolean z7 = z4;
                mvImageChooseAdapter.getClass();
                if (!TextUtils.isEmpty(c0qxo2.v)) {
                    TextView textView2 = (TextView) c0qxo2.i.LIZ();
                    textView2.setVisibility(0);
                    textView2.setText(c0qxo2.v);
                }
                final DmtTextView dmtTextView = (DmtTextView) c0qxo2.i.LIZ();
                dmtTextView.setVisibility(0);
                MyMediaModel myMediaModel3 = c0qxo2.g;
                if (EnableTarotV2.LIZ()) {
                    mvImageChooseAdapter.Q = C0QZ8.LIZLLL(mvImageChooseAdapter.f.i);
                } else if (mvImageChooseAdapter.P == null) {
                    mvImageChooseAdapter.P = Tarot.LJIIIIZZ.LIZ(dmtTextView.getContext(), mvImageChooseAdapter.f.i);
                }
                dmtTextView.setTag(myMediaModel3.getFileLocalUriPath());
                if (!z7) {
                    dmtTextView.setVisibility(8);
                    return null;
                }
                dmtTextView.setVisibility(0);
                Tarot tarot = mvImageChooseAdapter.P;
                if (tarot != null) {
                    tarot.LIZJ(Uri.parse(myMediaModel3.getFileLocalUriPath())).LIZJ(new InterfaceC1880400yvL<C1879630yu6>() { // from class: X.0QXn
                        @Override // X.InterfaceC1880400yvL
                        public final void LIZ(AbstractC1880370yvI abstractC1880370yvI) {
                            DmtTextView dmtTextView2 = dmtTextView;
                            TimonTransmit.android_view_View_post(dmtTextView2, new ARunnableS352S0100000_16(dmtTextView2, 4));
                        }

                        @Override // X.InterfaceC1880400yvL
                        public final void LIZIZ(C0QQ5<C1879630yu6> c0qq5) {
                            DmtTextView dmtTextView2 = dmtTextView;
                            TimonTransmit.android_view_View_post(dmtTextView2, new ARunnableS153S0200000_16(dmtTextView2, c0qq5, 0));
                        }

                        @Override // X.InterfaceC1880400yvL
                        public final void LIZJ(C0QQ5<C1879630yu6> c0qq5) {
                            DmtTextView dmtTextView2 = dmtTextView;
                            TimonTransmit.android_view_View_post(dmtTextView2, new ARunnableS153S0200000_16(dmtTextView2, c0qq5, 1));
                        }

                        @Override // X.InterfaceC1880400yvL
                        public final void LIZLLL(AbstractC1880370yvI abstractC1880370yvI) {
                            DmtTextView dmtTextView2 = dmtTextView;
                            TimonTransmit.android_view_View_post(dmtTextView2, new ARunnableS345S0100000_8(dmtTextView2, 5));
                        }

                        @Override // X.InterfaceC1880400yvL
                        public final void LJ(C0QQ5<C1879630yu6> c0qq5) {
                            DmtTextView dmtTextView2 = dmtTextView;
                            TimonTransmit.android_view_View_post(dmtTextView2, new ARunnableS352S0100000_16(dmtTextView2, 2));
                        }

                        @Override // X.InterfaceC1880400yvL
                        public final void LJFF(C0QQ5<C1879630yu6> c0qq5) {
                            String str3;
                            C1879630yu6 result = c0qq5.getResult();
                            if (result == null) {
                                return;
                            }
                            String str4 = result.LJI().LIZ;
                            C756160Ted c756160Ted = result.LIZIZ;
                            C756160Ted c756160Ted2 = result.LJI().LIZIZ;
                            if (dmtTextView.getTag() != null) {
                                str3 = (String) dmtTextView.getTag();
                            } else {
                                str3 = "";
                            }
                            if (!str3.equals(result.LIZ.toString())) {
                                return;
                            }
                            DmtTextView dmtTextView2 = dmtTextView;
                            TimonTransmit.android_view_View_post(dmtTextView2, new ARunnableS3S1500000_53(dmtTextView2, c0qq5, c0qxo2, str4, c756160Ted, c756160Ted2, 0));
                        }
                    });
                    return null;
                }
                TarotV2 tarotV2 = mvImageChooseAdapter.Q;
                if (tarotV2 == null || !(mvImageChooseAdapter.g instanceof LifecycleOwner)) {
                    return null;
                }
                tarotV2.LIZJ(Uri.parse(myMediaModel3.getFileLocalUriPath())).LJFF((LifecycleOwner) mvImageChooseAdapter.g, new InterfaceC1880400yvL<C1879630yu6>() { // from class: X.0QXo
                    @Override // X.InterfaceC1880400yvL
                    public final void LIZ(AbstractC1880370yvI abstractC1880370yvI) {
                        DmtTextView dmtTextView2 = dmtTextView;
                        TimonTransmit.android_view_View_post(dmtTextView2, new ARunnableS352S0100000_16(dmtTextView2, 6));
                    }

                    @Override // X.InterfaceC1880400yvL
                    public final void LIZIZ(C0QQ5<C1879630yu6> c0qq5) {
                        DmtTextView dmtTextView2 = dmtTextView;
                        TimonTransmit.android_view_View_post(dmtTextView2, new ARunnableS153S0200000_16(dmtTextView2, c0qq5, 3));
                    }

                    @Override // X.InterfaceC1880400yvL
                    public final void LIZJ(C0QQ5<C1879630yu6> c0qq5) {
                        DmtTextView dmtTextView2 = dmtTextView;
                        TimonTransmit.android_view_View_post(dmtTextView2, new ARunnableS153S0200000_16(dmtTextView2, c0qq5, 2));
                    }

                    @Override // X.InterfaceC1880400yvL
                    public final void LIZLLL(AbstractC1880370yvI abstractC1880370yvI) {
                        DmtTextView dmtTextView2 = dmtTextView;
                        TimonTransmit.android_view_View_post(dmtTextView2, new ARunnableS345S0100000_8(dmtTextView2, 6));
                    }

                    @Override // X.InterfaceC1880400yvL
                    public final void LJ(C0QQ5<C1879630yu6> c0qq5) {
                        DmtTextView dmtTextView2 = dmtTextView;
                        TimonTransmit.android_view_View_post(dmtTextView2, new ARunnableS352S0100000_16(dmtTextView2, 5));
                    }

                    @Override // X.InterfaceC1880400yvL
                    public final void LJFF(C0QQ5<C1879630yu6> c0qq5) {
                        String str3;
                        C1879630yu6 result = c0qq5.getResult();
                        if (result == null) {
                            return;
                        }
                        String str4 = result.LJI().LIZ;
                        C756160Ted c756160Ted = result.LIZIZ;
                        C756160Ted c756160Ted2 = result.LJI().LIZIZ;
                        if (dmtTextView.getTag() != null) {
                            str3 = (String) dmtTextView.getTag();
                        } else {
                            str3 = "";
                        }
                        if (!str3.equals(result.LIZ.toString())) {
                            return;
                        }
                        DmtTextView dmtTextView2 = dmtTextView;
                        TimonTransmit.android_view_View_post(dmtTextView2, new ARunnableS3S1500000_53(dmtTextView2, c0qq5, c0qxo2, str4, c756160Ted, c756160Ted2, 1));
                    }
                });
                return null;
            }
        };
        if (z4) {
            int i7 = c0qxo.g.b;
            if (C0QQO.LIZLLL(Integer.valueOf(c0qxo.w.f.a)) || ExtensionKt.LJIIIIZZ(c0qxo.w.f.a) || ExtensionKt.LIZLLL(c0qxo.w.f.a) || ExtensionKt.LJII(c0qxo.w.f.a) || (AlbumExtensionKt.LIZJ(c0qxo.w.f) && !c0qxo.w.r)) {
                c0qxo.b.setText("");
                c0qxo.b.setBackgroundResource(R.drawable.__res_0x7f0833c1);
                c0qxo.h.LIZIZ(0);
                if (MaterialFollowupAlbumAbilityUnified.LIZ()) {
                    c0qxo.d.setBackground(null);
                }
            } else if (c0qxo.o == AlbumItemIconMode.MODE_ICON_TICK.getValue()) {
                c0qxo.b.setText("");
                c0qxo.b.setBackgroundResource(R.drawable.__res_0x7f080677);
                TextView textView2 = c0qxo.b;
                textView2.setContentDescription(c0qxo.h2(textView2.getContentDescription(), c0qxo.g, true));
            } else if (c0qxo.o == AlbumItemIconMode.MODE_ICON_NUMBER.getValue()) {
                c0qxo.b.setText(String.valueOf(i7));
                c0qxo.b.setBackgroundResource(R.drawable.__res_0x7f08060f);
                TextView textView3 = c0qxo.b;
                textView3.setContentDescription(c0qxo.h2(textView3.getContentDescription(), c0qxo.g, true));
            } else if (c0qxo.o == AlbumItemIconMode.MODE_ICON_REPEAT.getValue()) {
                c0qxo.b.setText("");
                c0qxo.b.setBackgroundResource(R.drawable.__res_0x7f0833be);
                c0qxo.h.LIZIZ(0);
            }
            i4 = 0;
            f = 1.0f;
            f2 = 1.0f;
        } else {
            c0qxo.b.setText("");
            TextView textView4 = c0qxo.b;
            textView4.setContentDescription(c0qxo.h2(textView4.getContentDescription(), c0qxo.g, false));
            if (C0QQO.LIZLLL(Integer.valueOf(c0qxo.w.f.a)) || ExtensionKt.LJIIIIZZ(c0qxo.w.f.a) || ExtensionKt.LIZLLL(c0qxo.w.f.a) || ExtensionKt.LJII(c0qxo.w.f.a) || (AlbumExtensionKt.LIZJ(c0qxo.w.f) && !c0qxo.w.r)) {
                c0qxo.b.setBackgroundResource(R.drawable.__res_0x7f0833c1);
                c0qxo.b.setContentDescription(c0qxo.w.A.get(R.string.__res_0x7f11238d));
                ViewGroup.LayoutParams layoutParams = c0qxo.b.getLayoutParams();
                layoutParams.height = C427150GiE.LIZ(18.0d);
                layoutParams.width = C427150GiE.LIZ(18.0d);
                if (MaterialFollowupAlbumAbilityUnified.LIZ()) {
                    c0qxo.d.setBackground(null);
                }
            } else if (c0qxo.o == AlbumItemIconMode.MODE_ICON_REPEAT.getValue()) {
                c0qxo.b.setBackgroundResource(R.drawable.__res_0x7f0833be);
            } else {
                c0qxo.b.setBackgroundResource(R.drawable.__res_0x7f080611);
            }
            if (c0qxo.g.isVideoType() || this.o.LJII() ? LLLLLJIL(c0qxo.g) || (c0qxo.g.isVideoType() || this.d <= 0 ? !c0qxo.g.isVideoType() || this.c <= 0 ? this.o.LIZ() || !LLLLLJLJLL(c0qxo.g) || (CusameLoopFillingSlotTemplate.LIZ(this.f.z) && !this.o.LIZJ(c0qxo.g)) : this.o.LIZ() || this.o.LJIILL() || !LLLLLJLJLL(c0qxo.g) : this.o.LIZLLL() || !LLLLLJLJLL(c0qxo.g)) : this.o.LJIIIIZZ() || !LLLLLJLJLL(c0qxo.g)) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            i4 = 4;
            f2 = 0.0f;
        }
        if (c0qxo.a.getAlpha() != f) {
            c0qxo.a.setAlpha(f);
        }
        if (C0QQO.LIZIZ(C0QQO.LIZ)) {
            if (z) {
                if (i4 == 4) {
                    c0qxo.e.animate().alpha(f2).setDuration(300L).withEndAction(new ARunnableS37S0101000_16(c0qxo, i4, 0)).start();
                } else {
                    c0qxo.e.setVisibility(i4);
                    c0qxo.e.animate().alpha(f2).setDuration(300L).start();
                }
            } else {
                c0qxo.e.setVisibility(i4);
            }
        }
        c0qxo.a.setPlaceholderImage(this.C);
        if (myMediaModel.isLivePhotoType() && AlbumExtensionKt.LJII(this.f)) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0qxo.j2(z5);
        if (!z) {
            String string = FileAdapterUtils.LJII(myMediaModel.getFileLocalUriPath()).toString();
            String editedFileLocalUriPath = myMediaModel.getEditedFileLocalUriPath();
            if (FileUtils.LIZ(editedFileLocalUriPath) && !TextUtils.equals(c0qxo.f, editedFileLocalUriPath)) {
                c0qxo.f = editedFileLocalUriPath;
                LLLLLIL(c0qxo, i);
            } else if (!TextUtils.equals(c0qxo.f, string)) {
                c0qxo.f = string;
                if (this.q != null) {
                    if (1 == myMediaModel.getType()) {
                        i6 = 1;
                    } else {
                        i6 = 3;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Bitmap thumbnail = this.q.getThumbnail((int) myMediaModel.getId(), myMediaModel.getDate(), i6, 2, null);
                    if (thumbnail != null) {
                        j = 0;
                        i5 = 4;
                        LLLLZI(c0qxo, i, System.currentTimeMillis() - jCurrentTimeMillis, "vboost", true);
                        if (thumbnail != null) {
                            float rotateDegree = myMediaModel.getRotateDegree();
                            Object tag = c0qxo.a.getTag(R.id.kfk);
                            if (tag instanceof Bitmap) {
                                Bitmap bitmap = (Bitmap) tag;
                                if (!bitmap.isRecycled()) {
                                    bitmap.recycle();
                                }
                                c0qxo.a.setTag(R.id.kfk, null);
                            }
                            if (rotateDegree != 0.0f) {
                                int width = thumbnail.getWidth();
                                int height = thumbnail.getHeight();
                                Matrix matrix = new Matrix();
                                matrix.setRotate(rotateDegree);
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(thumbnail, 0, 0, width, height, matrix, false);
                                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                if (!Intrinsics.areEqual(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, thumbnail)) {
                                    thumbnail.recycle();
                                }
                                thumbnail = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                            }
                            c0qxo.a.setTag(R.id.kfk, thumbnail);
                            c0qxo.a.setImageBitmap(thumbnail);
                        }
                    } else {
                        i5 = 4;
                        j = 0;
                    }
                } else {
                    i5 = 4;
                    j = 0;
                }
                LLLLLIL(c0qxo, i);
            }
            i5 = 4;
            j = 0;
        } else {
            i5 = 4;
            j = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c0qxo.itemView, new View.OnLongClickListener(myMediaModel, i) { // from class: X.0QXj
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                this.a.getClass();
                return false;
            }
        });
        AbstractViewOnClickListenerC693200R0x abstractViewOnClickListenerC693200R0x = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0QXZ
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                if (C13384055n.LIZIZ(this.e.x, 150L)) {
                    return;
                }
                MvImageChooseAdapter mvImageChooseAdapter = this.e;
                C0QXO c0qxo2 = c0qxo;
                MyMediaModel myMediaModel3 = c0qxo2.g;
                int adapterPosition = c0qxo2.getAdapterPosition();
                MvImageChooseAdapter.ClickFrom clickFrom = MvImageChooseAdapter.ClickFrom.THUMBNAIL;
                mvImageChooseAdapter.LLLLLLZ(myMediaModel3, adapterPosition, clickFrom);
                MvImageChooseAdapter mvImageChooseAdapter2 = this.e;
                C0QXO c0qxo3 = c0qxo;
                mvImageChooseAdapter2.LLLLLLLZIL(c0qxo3.g, c0qxo3.getAdapterPosition(), clickFrom);
            }
        };
        C0QXQ c0qxq = new C0QXQ(this, c0qxo, myMediaModel);
        C0QXS c0qxs = new C0QXS(this, c0qxo, myMediaModel);
        AbstractViewOnClickListenerC693200R0x abstractViewOnClickListenerC693200R0x2 = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0QXU
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                C0QXV c0qxv;
                if (C13384055n.LIZIZ(this.e.x, 150L)) {
                    return;
                }
                MvImageChooseAdapter mvImageChooseAdapter = this.e;
                MyMediaModel myMediaModel3 = c0qxo.g;
                mvImageChooseAdapter.getClass();
                if (myMediaModel3.isLivePhotoType() && myMediaModel3.y != null && myMediaModel3.b >= 0) {
                    if ((!mvImageChooseAdapter.LLLLLZIL() || (ExtensionKt.LJIIIIZZ(mvImageChooseAdapter.f.a) && EnableGenericTemplateSupportLivePhoto.LIZ())) && (c0qxv = mvImageChooseAdapter.o) != null) {
                        c0qxv.LJIIIZ(myMediaModel3, null);
                    }
                }
            }
        };
        if (!C0QQO.LIZLLL(Integer.valueOf(this.f.a)) && !ExtensionKt.LJIIIIZZ(this.f.a) && !ExtensionKt.LIZLLL(this.f.a) && !ExtensionKt.LJII(this.f.a)) {
            if (AlbumExtensionKt.LIZJ(this.f) && !this.r) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0qxo.itemView, c0qxq);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0qxo.d, c0qxs);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0qxo.itemView, c0qxq);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0qxo.d, abstractViewOnClickListenerC693200R0x);
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0qxo.itemView, abstractViewOnClickListenerC693200R0x);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0qxo.d, c0qxq);
        }
        View view = c0qxo.j.LIZJ;
        if (view != null && AlbumChangeLivePhotoState.LIZ()) {
            if (c0qxo.g.b >= 0) {
                z6 = true;
            } else {
                z6 = false;
                abstractViewOnClickListenerC693200R0x2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, abstractViewOnClickListenerC693200R0x2);
            view.setClickable(z6);
            view.setFocusable(z6);
            if (!z6) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS250S0000000_16(0));
            }
        }
        if (myMediaModel.getType() == i5) {
            if (myMediaModel.getDuration() == j && (vEVideoFileInfoLIZIZ = C515440K3f.LIZIZ(myMediaModel.getFileLocalUriPath())) != null) {
                myMediaModel.setDuration(vEVideoFileInfoLIZIZ.duration);
            }
            int iRound = Math.round((myMediaModel.getDuration() * 1.0f) / 1000.0f);
            TextView textView5 = c0qxo.c;
            int i8 = iRound % 60;
            int i9 = iRound / 60;
            int i10 = i9 / 60;
            int i11 = i9 % 60;
            if (i10 == 0) {
                str = String.format(Locale.CHINA, "%02d:%02d", Integer.valueOf(i11), Integer.valueOf(i8));
            } else {
                str = String.format(Locale.CHINA, "%02d:%02d:%02d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i8));
            }
            textView5.setText(str);
            c0qxo.c.setVisibility(0);
        } else {
            c0qxo.c.setVisibility(8);
        }
        if (i == 0) {
            PerfStepMonitor.LIZ.step("creative_tools_pref_path_album_first_frame", "adapter_on_bind_first_complete", null);
            AVPerformance.a.step("tool_performance_open_album_panel", "MvImageChooseAdapter#onBindFirst");
        } else {
            if (i != LLLLLLLLL()) {
                return;
            }
            PerfStepMonitor.LIZ.step("creative_tools_pref_path_album_first_frame", "adapter_all_on_bind_complete", null);
            AVPerformance.a.step("tool_performance_open_album_panel", "MvImageChooseAdapter#allOnBindComplete");
        }
    }

    public final void LLLLZI(C0QXO c0qxo, int i, long j, String str, boolean z) {
        String str2;
        this.V++;
        if (z && c0qxo.p) {
            AlbumExecutors.LIZ().execute(new ARunnableS37S0201000_16(this, c0qxo, i, 1));
        }
        if (this.f8590Y) {
            this.f8590Y = false;
            IPM.LIZ.LJI("tool_perf_record_open_album", "render_first_image", null, null);
            PerfStepMonitor.LIZ.step("creative_tools_pref_path_album_first_frame", "album_first_image_load", null);
            ImageRequestMobUtils.LIZ(j);
        }
        if (i <= LLLLLLLLL() && this.V < LLLLLLLLL() + 1) {
            MyMediaModel myMediaModel = c0qxo.g;
            if (myMediaModel.getType() == 4) {
                this.H0++;
                str2 = UGCMonitor.TYPE_VIDEO;
            } else {
                this.L0++;
                str2 = UGCMonitor.TYPE_PHOTO;
            }
            AvAlbumModel avAlbumModel = this.f;
            ImageRequestMobUtils.LIZJ(new C2384081IEh(str2, myMediaModel.getMimeType(), j, i, myMediaModel.getWidth(), myMediaModel.getHeight(), myMediaModel.getHeight() * myMediaModel.getWidth(), avAlbumModel.c, avAlbumModel.d, avAlbumModel.a, str, z ? 1 : 0));
        } else if (!this.W) {
            this.W = true;
            new AObjectS496S0100000_16(this, 0);
            ImageThumbnailMob.LIZLLL(j, this.s, i, this.f);
            int iLLLLLLLLL = LLLLLLLLL() + 1;
            IPM.LIZ.LIZLLL("tool_perf_record_open_album", "render_all_image", null, null);
            int i2 = this.s;
            int i3 = this.H0;
            int i4 = this.L0;
            int i5 = this.k;
            int i6 = this.Z;
            String strValueOf = String.valueOf((i6 * 1.0f) / iLLLLLLLLL);
            AvAlbumModel avAlbumModel2 = this.f;
            ImageRequestMobUtils.LIZIZ(new C2384091IEi(System.currentTimeMillis() - this.f8589X, i2, iLLLLLLLLL, i3, i4, i5, i6, strValueOf, avAlbumModel2.c, avAlbumModel2.d, avAlbumModel2.a));
            this.Z = 0;
            this.f8589X = 0L;
            this.L0 = 0;
            this.H0 = 0;
            long jCurrentTimeMillis = System.currentTimeMillis();
            C0QUI c0qui = this.p;
            if (c0qui != null) {
                c0qui.LIZ(i, jCurrentTimeMillis);
            }
            Iterator it = new ArrayList(this.V0).iterator();
            while (it.hasNext()) {
                ((C0QUI) it.next()).LIZ(i, jCurrentTimeMillis);
            }
        }
        if (!z) {
            ThreadPoolHelper.getIOExecutor().submit(new ARunnableS37S0201000_16(this, c0qxo, i, 0));
        }
    }

    public MvImageChooseAdapter(Context context, int i, int i2, boolean z, boolean z2, List<MyMediaModel> list, Scene scene) {
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.l = -1;
        this.u = new LinkedHashSet();
        this.v = new ArrayList<>();
        this.w = 1;
        this.y = new ArrayList();
        this.z = new CompositeDisposable();
        SparseArray<String> sparseArray = new SparseArray<>();
        this.A = sparseArray;
        this.B = true;
        this.C = R.drawable.__res_0x7f080a9d;
        this.D = SettingsManager.getInstance().getIntValue("album_mob_setting_content_show_probe_gap", 15);
        this.E = SettingsManager.getInstance().getFloatValue("album_mob_setting_content_show_max_velocity", 4.0f);
        this.G = FileAdapterUtils.LJIL();
        this.H = false;
        this.I = false;
        this.K = 0;
        this.M = false;
        this.P = null;
        this.Q = null;
        this.R = 0;
        this.S = 0;
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
        imageDecodeOptionsBuilderNewBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        this.T = imageDecodeOptionsBuilderNewBuilder.build();
        this.U = new C1776430wDe(new C1775860wCj(null));
        this.V = 0;
        this.W = false;
        this.f8589X = 0L;
        this.f8590Y = true;
        this.Z = 0;
        this.H0 = 0;
        this.L0 = 0;
        this.P0 = 0;
        this.V0 = new ArrayList();
        this.g = context;
        this.h = scene;
        this.k = i;
        this.F = UIUtils.getScreenHeight(context);
        int screenWidth = (UIUtils.getScreenWidth(context) - ((i - 1) * ((int) UIUtils.dip2Px(context, 1.5f)))) / i;
        this.j = screenWidth;
        this.R = screenWidth;
        this.S = screenWidth;
        this.s = i2;
        this.f8592t = z2;
        this.q = CapabilityScheduler.requestImageThumbFetcher();
        this.r = z;
        if (!C676810QZw.LIZ(list)) {
            arrayList.addAll(list);
        }
        sparseArray.put(R.string.__res_0x7f112387, context.getString(R.string.__res_0x7f112387));
        sparseArray.put(R.string.__res_0x7f11239a, context.getString(R.string.__res_0x7f11239a));
        sparseArray.put(R.string.__res_0x7f1123ab, context.getString(R.string.__res_0x7f1123ab));
        sparseArray.put(R.string.__res_0x7f1123aa, context.getString(R.string.__res_0x7f1123aa));
        sparseArray.put(R.string.__res_0x7f1123a8, context.getString(R.string.__res_0x7f1123a8));
        sparseArray.put(R.string.__res_0x7f1123ae, context.getString(R.string.__res_0x7f1123ae));
        sparseArray.put(R.string.__res_0x7f1123a7, context.getString(R.string.__res_0x7f1123a7));
        sparseArray.put(R.string.__res_0x7f112399, context.getString(R.string.__res_0x7f112399));
        sparseArray.put(R.string.__res_0x7f112384, context.getString(R.string.__res_0x7f112384));
        sparseArray.put(R.string.__res_0x7f112380, context.getString(R.string.__res_0x7f112380));
        sparseArray.put(R.string.__res_0x7f11238d, context.getString(R.string.__res_0x7f11238d));
        sparseArray.put(R.string.__res_0x7f1104f5, context.getString(R.string.__res_0x7f1104f5));
    }
}
