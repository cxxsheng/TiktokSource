package com.bytedance.android.shopping.commentv3.uitree.list;

import X.C0DMN;
import X.C15R7;
import X.C15R8;
import X.C15RD;
import X.C15RP;
import X.C20559115Qc;
import X.C20559815Qj;
import X.C20559915Qk;
import X.C20561015Qv;
import X.C506120JmJ;
import X.InterfaceC20556715Pe;
import X.InterfaceC20559415Qf;
import Y.ASListenerS14S0200000_42;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitorFactory;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentNpsVersion;
import com.bytedance.android.shopping.anchorv3.commentv2.model.EcCommentNpsExitReason;
import com.bytedance.android.shopping.commentv3.base.BaseCommentUI;
import com.bytedance.android.shopping.commentv3.data.CommentDataCenter;
import com.bytedance.android.shopping.commentv3.data.ComponentType;
import com.bytedance.android.shopping.commentv3.data.FetchFrom;
import com.bytedance.android.shopping.commentv3.data.interfaces.ICommentComponent;
import com.bytedance.android.shopping.commentv3.uitree.list.CommentListUI;
import com.bytedance.android.shopping.commentv3.uitree.list.rvkit.CommentAdapter;
import com.bytedance.android.shopping.commentv3.uitree.list.rvkit.OffsetLayoutManager;
import com.bytedance.android.shopping.commentv3.uitree.list.rvkit.viewholder.CommentMediaViewHolder;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class CommentListUI extends BaseCommentUI<C20559915Qk, C20559815Qj> implements InterfaceC20559415Qf {
    public RecyclerView i;
    public ImageView j;
    public CommentAdapter k;
    public final C15R7 l = new IECJsEventSubscriber() { // from class: X.15R7
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Iterable arrayList;
            List arrayList2;
            Intrinsics.checkNotNullParameter(params, "params");
            if (params.optInt("version", CommentNpsVersion.DEFAULT.getVersion()) == CommentNpsVersion.NEW_NPS.getVersion()) {
                CommentListUI commentListUI = this.LIZ;
                commentListUI.getClass();
                int iOptInt = params.optInt(MiPushCommandMessage.KEY_REASON, EcCommentNpsExitReason.INVALID_REASON.getReason());
                if (iOptInt == EcCommentNpsExitReason.SUBMIT.getReason() || iOptInt == EcCommentNpsExitReason.CLOSE.getReason()) {
                    String str = C359160Dvr.LIZ;
                    ECSPService.INSTANCE.setLong(C359160Dvr.LIZIZ, System.currentTimeMillis() + C359170Dvs.LIZ());
                    CommentAdapter commentAdapter = commentListUI.k;
                    if (commentAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        commentAdapter = null;
                    }
                    Iterator it = ((ArrayList) commentAdapter.v).iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(((ICommentComponent) it.next()).getComponentType(), ComponentType.COMMENT_NPS.getType())) {
                            if (i >= 0) {
                                ((ArrayList) commentAdapter.v).remove(i);
                                commentAdapter.notifyItemRemoved(i);
                            }
                        } else {
                            i++;
                        }
                    }
                    C15RP c15rp = commentListUI.e;
                    if (c15rp != null) {
                        c15rp.LJII = false;
                        CommentDataCenter commentDataCenter = c15rp.LJFF;
                        C15R8 c15r8LIZLLL = commentDataCenter.LJIIZILJ.LIZLLL();
                        if (c15r8LIZLLL == null || (arrayList = c15r8LIZLLL.LIZ) == null) {
                            arrayList = new ArrayList();
                        }
                        C15R8 c15r8LIZLLL2 = commentDataCenter.LJIIZILJ.LIZLLL();
                        if (c15r8LIZLLL2 == null || (arrayList2 = c15r8LIZLLL2.LIZIZ) == null) {
                            arrayList2 = new ArrayList();
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : arrayList) {
                            if (true ^ Intrinsics.areEqual(((ICommentComponent) obj).getComponentType(), ComponentType.COMMENT_NPS.getType())) {
                                arrayList3.add(obj);
                            }
                        }
                        commentDataCenter.LJIIZILJ.LJFF(new C15R8(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3), arrayList2, true, FetchFrom.REMOVE_NPS), false);
                    }
                }
            }
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7098m = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(108));
    public final int n = 10;

    @Override // com.bytedance.android.shopping.commentv3.base.BaseCommentUI, X.C15QT, X.C15QV, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C15QT
    public final InterfaceC20556715Pe LJI() {
        List list = null;
        return new C20559915Qk(new C15R8(list, list, 15));
    }

    @Override // X.InterfaceC20559415Qf
    public final void LJFF() {
        LinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView = this.i;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            linearLayoutManager.scrollToPositionWithOffset(0, 0);
        }
    }

    @Override // X.C15QT, X.C15QV
    public final void onDestroy() {
        super.onDestroy();
        List<CommentMediaViewHolder> list = CommentMediaViewHolder.j;
        C20561015Qv.LIZ();
        ECLiveHybridUtil.unregisterJsEventSubscriber("nps_data_sync", this.l);
        if (C15RD.LIZ()) {
            C0DMN.LIZ.getClass();
            if (C0DMN.LIZIZ()) {
                FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
                String sceneName = MonitorScenes.EC_PRODUCT_COMMENT_PAGE.getSceneName();
                companion.getClass();
                Intrinsics.checkNotNullParameter(sceneName, "sceneName");
                FpsMonitorFactory.LIZIZ.remove(sceneName);
                return;
            }
            FpsMonitorFactory.Companion companion2 = FpsMonitorFactory.Companion;
            String sceneName2 = MonitorScenes.EC_SHOP_COMMENT_PAGE.getSceneName();
            companion2.getClass();
            Intrinsics.checkNotNullParameter(sceneName2, "sceneName");
            FpsMonitorFactory.LIZIZ.remove(sceneName2);
        }
    }

    @Override // com.bytedance.android.shopping.commentv3.base.BaseCommentUI, X.C15QT, X.C15QV
    public final void onCreate() {
        RecyclerView recyclerView;
        ImageView imageView;
        int screenWidth;
        int i;
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        super.onCreate();
        View view = this.c;
        if (view != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eam);
        } else {
            recyclerView = null;
        }
        if (!(recyclerView instanceof RecyclerView)) {
            recyclerView = null;
        }
        this.i = recyclerView;
        View view2 = this.c;
        if (view2 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.eak);
        } else {
            imageView = null;
        }
        if (!(imageView instanceof ImageView)) {
            imageView = null;
        }
        this.j = imageView;
        Context context = this.d;
        if (context != null && (screenWidth = ScreenUtils.getScreenWidth(context)) >= 0) {
            C15RP c15rp = this.e;
            if (c15rp != null && c15rp.LIZJ()) {
                i = R.drawable.__res_0x7f0818f0;
            } else {
                i = R.drawable.__res_0x7f0818ef;
            }
            Drawable drawable = ResourceHelper.Companion.getDrawable(context, i);
            if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                ImageView imageView2 = this.j;
                if (imageView2 != null) {
                    imageView2.setImageBitmap(bitmap);
                }
                if (bitmap.getWidth() > 0) {
                    float width = screenWidth / bitmap.getWidth();
                    ImageView imageView3 = this.j;
                    if (imageView3 != null) {
                        Matrix matrix = new Matrix();
                        matrix.setScale(width, width);
                        imageView3.setImageMatrix(matrix);
                    }
                }
            }
        }
        RecyclerView recyclerView2 = this.i;
        if (recyclerView2 != null) {
            Context context2 = recyclerView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            recyclerView2.setLayoutManager(new OffsetLayoutManager(context2, recyclerView2));
            if (C15RD.LIZ()) {
                C0DMN.LIZ.getClass();
                if (C0DMN.LIZIZ()) {
                    FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
                    MonitorScenes monitorScenes = MonitorScenes.EC_PRODUCT_COMMENT_PAGE;
                    companion.getClass();
                    FpsMonitorFactory.Companion.LIZLLL(monitorScenes).startRecyclerView(recyclerView2);
                } else {
                    FpsMonitorFactory.Companion companion2 = FpsMonitorFactory.Companion;
                    MonitorScenes monitorScenes2 = MonitorScenes.EC_SHOP_COMMENT_PAGE;
                    companion2.getClass();
                    FpsMonitorFactory.Companion.LIZLLL(monitorScenes2).startRecyclerView(recyclerView2);
                }
            }
            CommentAdapter commentAdapter = new CommentAdapter(this.g, recyclerView2);
            commentAdapter.LLLLIL();
            commentAdapter.r = new ALambdaS567S0200000_42(this, commentAdapter, 8);
            commentAdapter.g = LJIILIIL(44);
            commentAdapter.LLLLLIL(LJIILIIL(12), LJIILIIL(12));
            this.k = commentAdapter;
            recyclerView2.setAdapter(commentAdapter);
            recyclerView2.addOnScrollListener(new ASListenerS14S0200000_42(recyclerView2, this, 4));
        }
        this.b.observe(this, new C506120JmJ(new ALambdaS926S0100000_42(this, 64)));
        ECLiveHybridUtil.registerJsEventSubscriber("nps_data_sync", this.l);
    }

    @Override // X.InterfaceC20559415Qf
    public final void LIZ(C20559115Qc listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((List) this.f7098m.getValue()).add(listener);
    }
}
