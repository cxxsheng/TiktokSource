package com.ss.android.ugc.aweme.sticker.types;

import X.C0GR4;
import X.C0GU1;
import X.C0GX3;
import X.C0R63;
import X.C0RGW;
import X.C0RL3;
import X.C0ROY;
import X.C0RPS;
import X.C0RQ2;
import X.C0RQX;
import X.C1339120kqJ;
import X.C1876060yoL;
import X.C1DWT;
import X.C1FCH;
import X.C1FCJ;
import X.C1FCM;
import X.C1FD3;
import X.C1FD8;
import X.C1FDB;
import X.C1FDG;
import X.C1FDK;
import X.C1FDN;
import X.C1FDX;
import X.C1FDZ;
import X.C1G59;
import X.C2268221DjV;
import X.C2307291FCy;
import X.C2307341FDd;
import X.C2316521FfD;
import X.C676810QZw;
import X.C689040Qtf;
import X.C692300Qyv;
import X.C695940RBl;
import X.C697470RHi;
import X.C700330RSi;
import X.C701270RVy;
import X.HandlerC285110Azi;
import X.InterfaceC1826580xWX;
import X.InterfaceC2307201FCp;
import X.InterfaceC688550Qss;
import X.InterfaceC700130RRo;
import X.InterfaceC701250RVw;
import Y.AObjectS185S0100000_50;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.effecteditor.swig.EEStdStringVector;
import com.bytedance.ies.effecteditor.swig.UIAnnotationAssetUIMore;
import com.bytedance.ies.effecteditor.swig.UIAnnotationAssetUIMoreAlgorithmRequirement;
import com.bytedance.ies.effecteditor.swig.UIAnnotationUIType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detector.ImageDetectorImpl;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.FixRecordTabDisappear;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.EffectSdkExtra;
import com.ss.android.ugc.aweme.sticker.PlDataBean;
import com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener;
import com.ss.android.ugc.aweme.sticker.presenter.handler.mob.ClickContent;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.types.DiyPropParser;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadPicHandler;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.EffectSdkInfo;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.aweme.sticker.utils.PermissionUtilsKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.GetCustomizedEffectIDData;
import com.vivo.push.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS2S2101100_16;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class DiyPropUploadPicHandler extends C0RQ2 implements StickerViewStateListener, InterfaceC1826580xWX, ByteXGenericLifecycleObserver {
    public static boolean b1;
    public final boolean A;
    public Effect B;
    public UploadPicData C;
    public C1FCM D;
    public View E;
    public View F;
    public View G;
    public final ArrayList<MediaModel> H;
    public final Lazy H0;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f12839J;
    public EffectSdkInfo K;
    public final List<MediaData> L;
    public final Lazy L0;
    public int M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f12840O;
    public boolean P;
    public C0ROY P0;
    public final List<UploadPicData> Q;
    public ClickContent R;
    public int S;
    public int T;
    public String U;
    public String V;
    public final List<MediaData> V0;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f12841X;

    /* renamed from: Y, reason: collision with root package name */
    public final HandlerC285110Azi f12842Y;
    public final Lazy Z;
    public final FragmentActivity b;
    public final ObjectContainer c;
    public final C0GX3 d;
    public final C1FD8 e;
    public final C1FDK f;
    public final InterfaceC701250RVw g;
    public final Function1<List<MediaData>, Unit> h;
    public final Function1<List<String>, Unit> i;
    public final Function3<Effect, Handler, DialogInterface.OnDismissListener, Dialog> j;
    public final C689040Qtf<Boolean> k;
    public final Function3<Effect, List<MediaData>, List<MediaData>, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function3<Effect, String, String, Unit> f12843m;
    public final Function2<String, MediaData, Unit> n;
    public final Function3<Effect, String, String, Unit> o;
    public final InterfaceC2307201FCp p;
    public final InterfaceC700130RRo q;
    public final C1FDG r;
    public final Function0<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList<MediaData> f12844t;
    public final Function0<Boolean> u;
    public final C0GU1 v;
    public final ShortVideoContext w;
    public final Function1<Effect, Boolean> x;
    public final Function1<Effect, Unit> y;
    public final C692300Qyv<Boolean> z;

    public DiyPropUploadPicHandler() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJIILLIIL() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @Override // X.InterfaceC1826580xWX
    public final boolean isShow() {
        return this.f12839J;
    }

    public final LifecycleOwner LJIJJ() {
        return (LifecycleOwner) this.f12841X.getValue();
    }

    public final C1FD3 LJIJJLI() {
        return (C1FD3) this.H0.getValue();
    }

    public final C2307291FCy LJJ() {
        return (C2307291FCy) this.Z.getValue();
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJJIIZ() {
        this.f12839J = false;
        C1FCM c1fcm = this.D;
        if (c1fcm != null) {
            c1fcm.LJ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        C1FCM c1fcm = this.D;
        if (c1fcm != null) {
            c1fcm.LJJI = true;
            c1fcm.LJJ.dismiss();
        }
    }

    @Override // X.C0RQ2
    public final void LJ() {
        this.f12839J = false;
        C1FCM c1fcm = this.D;
        if (c1fcm != null) {
            c1fcm.LJ();
            c1fcm.LJIIJJI(null, true);
        }
        LJIILJJIL(true);
        DiyPropParser.LIZ = null;
        this.P0 = null;
    }

    public final void LJIIIIZZ() {
        if (!this.Q.isEmpty()) {
            Iterator it = ((ArrayList) this.Q).iterator();
            while (it.hasNext()) {
                UploadPicData uploadPicData = (UploadPicData) it.next();
                C1FCM c1fcm = this.D;
                if (c1fcm != null) {
                    c1fcm.LIZ(uploadPicData);
                }
            }
            ((ArrayList) this.Q).clear();
        }
    }

    public final void LJIILIIL() {
        View view;
        C1G59.LJI(C1339120kqJ.LIZIZ, "DiyPropParser#MultiSelectDone");
        View view2 = this.E;
        if (view2 != null && view2.getVisibility() == 0) {
            View view3 = this.E;
            if (view3 != null) {
                view3.callOnClick();
                return;
            }
            return;
        }
        View view4 = this.F;
        if (view4 != null && view4.getVisibility() == 0) {
            View view5 = this.F;
            if (view5 == null) {
                return;
            }
            view5.callOnClick();
            return;
        }
        View view6 = this.G;
        if (view6 == null || view6.getVisibility() != 0 || (view = this.G) == null) {
            return;
        }
        view.callOnClick();
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJIL() {
        C1FCM c1fcm;
        if (Intrinsics.areEqual(this.q.getCurrentEffect(), this.B) && this.B != null && (c1fcm = this.D) != null) {
            this.f12839J = true;
            c1fcm.LJIILJJIL(b1, this.K, null);
            if (C676810QZw.LIZ(this.H)) {
                LJIJJLI().LIZIZ();
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.H);
            LJJIJ(arrayList);
        }
    }

    public final void LJJIII() {
        C1FCM c1fcm;
        String imgPath;
        C1FCM c1fcm2 = this.D;
        if (c1fcm2 == null || c1fcm2.LIZLLL() <= 0) {
            return;
        }
        if (Intrinsics.areEqual(this.V, "multi_images")) {
            C1FCM c1fcm3 = this.D;
            if (c1fcm3 != null) {
                c1fcm3.LJIIIZ(this.L);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(this.V, "default") || (c1fcm = this.D) == null) {
            return;
        }
        UploadPicData uploadPicData = this.C;
        if (uploadPicData != null) {
            imgPath = uploadPicData.getImgPath();
        } else {
            imgPath = null;
        }
        c1fcm.LJIIJ(imgPath);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LJIILJJIL(false);
        this.H.clear();
        LJIJJLI().destory();
        C701270RVy.LIZIZ = true;
        C0GX3 c0gx3 = this.d;
        if (c0gx3 == null) {
            KeyEventDispatcher.Component component = this.b;
            if (!(component instanceof C0GX3) || (c0gx3 = (C0GX3) component) == null) {
                return;
            }
        }
        c0gx3.X((C0GR4) this.L0.getValue());
    }

    public final void LJJIIZI() {
        String effectId;
        int iLJFF;
        Boolean boolInvoke;
        C1FCM c1fcm = this.D;
        if (c1fcm != null) {
            if (FixRecordTabDisappear.LIZ() && !this.W && c1fcm.LIZ.getWindowVisibility() != 0) {
                return;
            }
            this.f12839J = true;
            EffectSdkInfo effectSdkInfo = this.K;
            String effectId2 = null;
            if (effectSdkInfo != null) {
                Function0<Boolean> function0 = this.s;
                if (function0 != null) {
                    boolInvoke = function0.invoke();
                } else {
                    boolInvoke = null;
                }
                effectSdkInfo.LJ = boolInvoke;
            }
            boolean z = b1;
            EffectSdkInfo effectSdkInfo2 = this.K;
            Effect effect = this.B;
            if (effect != null) {
                effectId2 = effect.getEffectId();
            }
            c1fcm.LJIILJJIL(z, effectSdkInfo2, effectId2);
            C2307291FCy c2307291FCyLJJ = LJJ();
            c2307291FCyLJJ.LIZIZ();
            c2307291FCyLJJ.LIZ = "pic";
            Effect effect2 = this.B;
            if (effect2 == null || (effectId = effect2.getEffectId()) == null) {
                effectId = "";
            }
            c2307291FCyLJJ.LJIIJ = effectId;
            c2307291FCyLJJ.LIZIZ = System.currentTimeMillis();
            InterfaceC2307201FCp interfaceC2307201FCp = this.p;
            if (interfaceC2307201FCp != null) {
                iLJFF = interfaceC2307201FCp.LJFF();
            } else {
                iLJFF = -1;
            }
            c2307291FCyLJJ.LJI = iLJFF;
            if (C676810QZw.LIZ(this.H)) {
                LJIJJLI().LIZIZ();
                LJJ().LJIIIIZZ = false;
                return;
            }
            LJJ().LJIIIIZZ = true;
            LJJ().LIZLLL = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.H);
            LJJIJ(arrayList);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJI(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (b1) {
            LJIILIIL();
            b1 = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJII(StickerViewStateListener.AnimateState state) {
        Effect effect;
        InterfaceC2307201FCp interfaceC2307201FCp;
        Intrinsics.checkNotNullParameter(state, "state");
        b1 = true;
        if (state == StickerViewStateListener.AnimateState.AFTER_ANIMATE && (effect = this.B) != null) {
            if (this.f12839J) {
                C1FCM c1fcm = this.D;
                if (c1fcm != null) {
                    Intrinsics.checkNotNull(effect);
                    effect.getEffectId();
                    if (c1fcm.LIZ.getVisibility() == 0 && (interfaceC2307201FCp = c1fcm.LJIIL) != null) {
                        c1fcm.LJIJI.getVisibility();
                        interfaceC2307201FCp.LJIILIIL();
                        return;
                    }
                    return;
                }
                return;
            }
            LJJIIZI();
        }
    }

    public final void LJJIIJ(MediaData mediaData) {
        String str;
        LJIIIZ(mediaData);
        C1FCM c1fcm = this.D;
        if (c1fcm != null) {
            c1fcm.LJIILLIIL();
            if (mediaData != null) {
                str = mediaData.LIZ;
            } else {
                str = null;
            }
            c1fcm.LJIIJ(str);
        }
        InterfaceC2307201FCp interfaceC2307201FCp = this.p;
        if (interfaceC2307201FCp != null) {
            UploadPicData uploadPicData = this.C;
            if (uploadPicData != null) {
                uploadPicData.getId();
            }
            UploadPicData uploadPicData2 = this.C;
            if (uploadPicData2 != null) {
                uploadPicData2.getStickerId();
            }
            interfaceC2307201FCp.LIZ("giphy_tab");
        }
        this.S = 0;
        this.T = 1;
        LJJII(false);
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        boolean z;
        Intrinsics.checkNotNullParameter(session, "session");
        if (!C0RQX.LJIJJLI(session.LIZ) && (!C0RQX.LJIJI(session.LIZ) || !DiyPropParser.LIZJ(session.LIZ))) {
            return false;
        }
        String unzipPath = session.LIZ.getUnzipPath();
        if (this.l != null) {
            z = true;
        } else {
            z = false;
        }
        EffectSdkInfo effectSdkInfoLJIIJ = DiyPropParser.LJIIJ(unzipPath, z);
        if (effectSdkInfoLJIIJ == null) {
            return false;
        }
        this.K = effectSdkInfoLJIIJ;
        Intrinsics.checkNotNull(effectSdkInfoLJIIJ);
        if (!effectSdkInfoLJIIJ.LIZ) {
            return false;
        }
        EffectSdkInfo effectSdkInfo = this.K;
        Intrinsics.checkNotNull(effectSdkInfo);
        if (effectSdkInfo.LJFF) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ(MediaData mediaData) {
        String algorithmImgK;
        String str = null;
        if (mediaData != null) {
            str = mediaData.LIZ;
        }
        if (FileUtils.LIZJ(str) && this.C != null) {
            C1FDK c1fdk = this.f;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            c1fdk.LIZ(str);
            Function2<String, MediaData, Unit> function2 = this.n;
            UploadPicData uploadPicData = this.C;
            if (uploadPicData != null && (algorithmImgK = uploadPicData.getAlgorithmImgK()) != null) {
                str2 = algorithmImgK;
            }
            Intrinsics.checkNotNull(mediaData);
            function2.invoke(str2, mediaData);
            C1FCM c1fcm = this.D;
            if (c1fcm != null) {
                C1FCH c1fch = c1fcm.LJIL;
                c1fch.LLLLIL();
                c1fch.notifyDataSetChanged();
                View viewLIZJ = c1fcm.LIZJ();
                if (viewLIZJ != null) {
                    viewLIZJ.setAlpha(0.4f);
                }
            }
            this.V = "gif_mode";
        }
    }

    public final void LJIILJJIL(boolean z) {
        String effectId;
        Function3<Effect, List<MediaData>, List<MediaData>, Unit> function3;
        C1FD3 c1fd3LJIJJLI = LJIJJLI();
        Effect effect = this.B;
        if (effect == null || (effectId = effect.getEffectId()) == null) {
            effectId = "";
        }
        c1fd3LJIJJLI.Nh(effectId);
        LJIJJLI().LIZ();
        LJIILL(z);
        if ((!this.L.isEmpty()) && !z && (function3 = this.l) != null) {
            function3.invoke(this.B, CollectionsKt___CollectionsKt.toList(this.L), CollectionsKt__CollectionsKt.emptyList());
        }
        this.I = false;
        this.P = false;
        C1FCM c1fcm = this.D;
        if (c1fcm != null) {
            c1fcm.LJI("clear_data");
            c1fcm.LIZIZ();
        }
        this.C = null;
        this.B = null;
        ((ArrayList) this.L).clear();
        ((ArrayList) this.V0).clear();
        Function1<List<MediaData>, Unit> function1 = this.h;
        if (function1 != null) {
            function1.invoke(CollectionsKt__CollectionsKt.emptyList());
        }
        this.V = "default";
    }

    public final void LJIILL(boolean z) {
        UploadPicData uploadPicData = this.C;
        if (uploadPicData != null) {
            Integer numValueOf = Integer.valueOf(uploadPicData.getMediaType());
            String str = "";
            if (numValueOf != null) {
                if (numValueOf.intValue() == 1) {
                    if (!z) {
                        Function3<Effect, String, String, Unit> function3 = this.f12843m;
                        Effect effect = this.B;
                        String algorithmImgK = uploadPicData.getAlgorithmImgK();
                        if (algorithmImgK == null) {
                            algorithmImgK = "";
                        }
                        function3.invoke(effect, algorithmImgK, "");
                    }
                } else if (numValueOf.intValue() == 3) {
                    Function2<String, MediaData, Unit> function2 = this.n;
                    String algorithmImgK2 = uploadPicData.getAlgorithmImgK();
                    if (algorithmImgK2 != null) {
                        str = algorithmImgK2;
                    }
                    String str2 = null;
                    int i = 0;
                    function2.invoke(str, new MediaData(3, i, 0L, i, "", str2, str2, str2, str2, BuildConfig.VERSION_CODE));
                    if (!((ArrayList) this.L).isEmpty()) {
                        Function3<Effect, List<MediaData>, List<MediaData>, Unit> function32 = this.l;
                        if (function32 != null) {
                            function32.invoke(this.B, CollectionsKt___CollectionsKt.toList(this.L), CollectionsKt__CollectionsKt.emptyList());
                        }
                        ((ArrayList) this.L).clear();
                    }
                }
            }
            this.V = "default";
        }
    }

    public final UploadPicData LJIJ(MediaData mediaData) {
        Integer numValueOf;
        UploadPicData uploadPicData;
        String effectId;
        String effectId2;
        if (mediaData != null) {
            numValueOf = Integer.valueOf(mediaData.LIZJ);
        } else {
            numValueOf = null;
        }
        String str = "";
        if (numValueOf != null) {
            if (numValueOf.intValue() == 1) {
                uploadPicData = new UploadPicData(mediaData.LIZ, "", true);
                uploadPicData.setMediaType(1);
                uploadPicData.setUserName(mediaData.LJ);
                uploadPicData.setMediaSource(mediaData.LJFF);
                uploadPicData.setId(mediaData.LIZLLL);
                Effect effect = this.B;
                if (effect != null && (effectId2 = effect.getEffectId()) != null) {
                    str = effectId2;
                }
                uploadPicData.setStickerId(str);
                Effect effect2 = this.B;
                if (effect2 != null) {
                    LJIIZILJ(effect2, uploadPicData, null);
                }
            } else if (numValueOf.intValue() == 3) {
                uploadPicData = new UploadPicData(mediaData.LIZ, "", true);
                uploadPicData.setMediaType(3);
                uploadPicData.setUserName(mediaData.LJ);
                uploadPicData.setMediaSource(mediaData.LJFF);
                uploadPicData.setId(mediaData.LIZLLL);
                Effect effect3 = this.B;
                if (effect3 != null && (effectId = effect3.getEffectId()) != null) {
                    str = effectId;
                }
                uploadPicData.setStickerId(str);
                Effect effect4 = this.B;
                if (effect4 != null) {
                    LJIIZILJ(effect4, uploadPicData, null);
                    return uploadPicData;
                }
            }
            return uploadPicData;
        }
        return null;
    }

    public final MediaData LJIJI(UploadPicData uploadPicData) {
        if (uploadPicData != null && uploadPicData.getImgPath() != null) {
            int mediaType = uploadPicData.getMediaType();
            String str = "";
            if (mediaType != 1) {
                if (mediaType == 3) {
                    String imgPath = uploadPicData.getImgPath();
                    if (imgPath == null) {
                        imgPath = "";
                    }
                    long j = 0;
                    int i = 3;
                    String id = uploadPicData.getId();
                    if (id != null) {
                        str = id;
                    }
                    String userName = uploadPicData.getUserName();
                    if (userName == null) {
                        userName = "GIPHY";
                    }
                    String mediaSource = uploadPicData.getMediaSource();
                    if (mediaSource == null) {
                        mediaSource = "media_tray";
                    }
                    int i2 = 0;
                    return new MediaData(i, i2, j, i2, imgPath, str, userName, mediaSource, null, 448);
                }
                return null;
            }
            String imgPath2 = uploadPicData.getImgPath();
            if (imgPath2 == null) {
                imgPath2 = "";
            }
            long j2 = 0;
            int i3 = 1;
            String id2 = uploadPicData.getId();
            if (id2 == null) {
                id2 = "";
            }
            String userName2 = uploadPicData.getUserName();
            if (userName2 != null) {
                str = userName2;
            }
            String mediaSource2 = uploadPicData.getMediaSource();
            if (mediaSource2 == null) {
                mediaSource2 = "unknown";
            }
            int i4 = 0;
            return new MediaData(i3, i4, j2, i4, imgPath2, id2, str, mediaSource2, null, 448);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(com.ss.android.ugc.effectmanager.effect.model.Effect r6) {
        /*
            r5 = this;
            X.1FCM r3 = r5.D
            if (r3 == 0) goto L21
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r5.B
            r2 = 0
            r3.LJIIJJI(r0, r2)
            kotlin.jvm.functions.Function1<com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.Boolean> r0 = r5.x
            if (r0 == 0) goto L21
            java.lang.Object r0 = r0.invoke(r6)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            android.view.View r0 = r3.LJIIZILJ
            if (r1 != 0) goto L1e
            r2 = 8
        L1e:
            r0.setVisibility(r2)
        L21:
            kotlin.jvm.functions.Function3<com.ss.android.ugc.effectmanager.effect.model.Effect, android.os.Handler, android.content.DialogInterface$OnDismissListener, android.app.Dialog> r3 = r5.j
            if (r3 == 0) goto L73
            androidx.fragment.app.FragmentActivity r0 = r5.b
            boolean r0 = r0.isFinishing()
            if (r0 == 0) goto L3f
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L2f:
            if (r0 == 0) goto L73
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6f
            X.1FCM r0 = r5.D
            if (r0 == 0) goto L3e
            r0.LJ()
        L3e:
            return
        L3f:
            X.0Azi r2 = r5.f12842Y
            Y.ADListenerS729S0100000_50 r1 = new Y.ADListenerS729S0100000_50
            r0 = 2
            r1.<init>(r5, r0)
            java.lang.Object r1 = r3.invoke(r6, r2, r1)
            android.app.Dialog r1 = (android.app.Dialog) r1
            if (r1 == 0) goto L6c
            androidx.fragment.app.FragmentActivity r0 = r5.b
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L6c
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(r1)     // Catch: java.lang.Exception -> L5d
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L5d
            goto L2f
        L5d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.st.ty.diy4"
            java.lang.String r0 = "sgudi"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L6c:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L2f
        L6f:
            r5.LJJIIZI()
            return
        L73:
            r5.LJJIIZI()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.types.DiyPropUploadPicHandler.LJJIFFI(com.ss.android.ugc.effectmanager.effect.model.Effect):void");
    }

    public final void LJJII(boolean z) {
        if (z) {
            Effect effect = this.B;
            if (effect != null) {
                String strName = this.R.name();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = strName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                new C1876060yoL(effect, lowerCase, this.U);
            }
        } else {
            Effect effect2 = this.B;
            if (effect2 != null) {
                String strName2 = this.R.name();
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String lowerCase2 = strName2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                new C1876060yoL(effect2, lowerCase2, this.U, String.valueOf(this.S), String.valueOf(this.T));
            }
        }
        this.R = ClickContent.DEFAULT;
        this.S = 0;
        this.T = 0;
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LIZIZ(View stickerView) {
        View viewLIZ;
        boolean z;
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        ViewStubCompat viewStubCompat = (ViewStubCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.y_7_res_0x7f0aa4f5);
        if (viewStubCompat != null && (viewLIZ = viewStubCompat.LIZ()) != null) {
            this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.f_o_res_0x7f0a2cf3);
            this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.f_j_res_0x7f0a2cee);
            this.G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.f_j_res_0x7f0a2cee);
            View view = this.E;
            this.q.LJIIZILJ();
            if (this.q.LJII()) {
                z = true;
            } else {
                z = false;
            }
            this.D = new C1FCM(viewLIZ, null, view, z, this.G, this.F, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.f_k_res_0x7f0a2cef), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.f_k_res_0x7f0a2cef), (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.pld), this.u, this.b, this.p, new C1FCJ() { // from class: X.1FCr
                @Override // X.C1FCJ
                public final void LJFF() {
                }

                @Override // X.C1FCJ
                public final void LIZLLL() {
                    this.LIZ.LJIILL(false);
                }

                @Override // X.C1FCJ
                public final void LJJLIIIJLLLLLLLZ() {
                    DiyPropUploadPicHandler diyPropUploadPicHandler = this.LIZ;
                    Function1<Effect, Unit> function1 = diyPropUploadPicHandler.y;
                    if (function1 != null) {
                        function1.invoke(diyPropUploadPicHandler.B);
                    }
                }

                @Override // X.C1FCJ
                public final void LIZ() {
                    this.LIZ.getClass();
                    DiyPropUploadPicHandler diyPropUploadPicHandler = this.LIZ;
                    ClickContent clickContent = ClickContent.GIPHY;
                    diyPropUploadPicHandler.R = clickContent;
                    diyPropUploadPicHandler.LJJI(10004);
                    this.LIZ.LJJII(true);
                    this.LIZ.R = clickContent;
                }

                @Override // X.C1FCJ
                public final void LIZIZ(boolean z2) {
                    this.LIZ.getClass();
                    DiyPropUploadPicHandler diyPropUploadPicHandler = this.LIZ;
                    ClickContent clickContent = ClickContent.ALBUM;
                    diyPropUploadPicHandler.R = clickContent;
                    diyPropUploadPicHandler.LJJI(10001);
                    DiyPropUploadPicHandler diyPropUploadPicHandler2 = this.LIZ;
                    InterfaceC2307201FCp interfaceC2307201FCp = diyPropUploadPicHandler2.p;
                    if (interfaceC2307201FCp != null) {
                        interfaceC2307201FCp.LJII(diyPropUploadPicHandler2.B);
                    }
                    this.LIZ.LJJII(true);
                    this.LIZ.R = clickContent;
                }

                @Override // X.C1FCJ
                public final void LJI(List<MediaData> imageList) {
                    Intrinsics.checkNotNullParameter(imageList, "imageList");
                    this.LIZ.getClass();
                    this.LIZ.LJIIJJI(imageList);
                    DiyPropUploadPicHandler diyPropUploadPicHandler = this.LIZ;
                    diyPropUploadPicHandler.R = ClickContent.PHOTO;
                    diyPropUploadPicHandler.S = ((ArrayList) imageList).size();
                    DiyPropUploadPicHandler diyPropUploadPicHandler2 = this.LIZ;
                    diyPropUploadPicHandler2.T = 0;
                    diyPropUploadPicHandler2.LJJII(false);
                }

                @Override // X.C1FCJ
                public final void LJ(UploadPicData uploadPicData, C1FCK c1fck) {
                    UploadPicData uploadPicData2;
                    String id;
                    boolean z2;
                    c1fck.onSuccess();
                    DiyPropUploadPicHandler diyPropUploadPicHandler = this.LIZ;
                    String stickerId = null;
                    if (uploadPicData != null) {
                        uploadPicData.setMediaSource("media_tray");
                        Effect effect = diyPropUploadPicHandler.B;
                        if (effect != null) {
                            diyPropUploadPicHandler.LJIIZILJ(effect, uploadPicData, null);
                        }
                        uploadPicData2 = uploadPicData;
                    } else {
                        uploadPicData2 = null;
                    }
                    diyPropUploadPicHandler.C = uploadPicData2;
                    MediaData mediaDataLJIJI = this.LIZ.LJIJI(uploadPicData);
                    if (uploadPicData != null && uploadPicData.getMediaType() == 3) {
                        this.LIZ.LJIIIZ(mediaDataLJIJI);
                        InterfaceC2307201FCp interfaceC2307201FCp = this.LIZ.p;
                        if (interfaceC2307201FCp != null) {
                            if (uploadPicData != null) {
                                id = uploadPicData.getId();
                                stickerId = uploadPicData.getStickerId();
                                if (uploadPicData.getMediaType() == 1) {
                                    z2 = true;
                                }
                                interfaceC2307201FCp.LJ(new C673890QOq(id, stickerId, z2), this.LIZ.B);
                            } else {
                                id = null;
                            }
                            z2 = false;
                            interfaceC2307201FCp.LJ(new C673890QOq(id, stickerId, z2), this.LIZ.B);
                        }
                        DiyPropUploadPicHandler diyPropUploadPicHandler2 = this.LIZ;
                        diyPropUploadPicHandler2.R = ClickContent.GIPHY_REUSE;
                        diyPropUploadPicHandler2.S = 0;
                        diyPropUploadPicHandler2.T = 1;
                    } else {
                        DiyPropUploadPicHandler diyPropUploadPicHandler3 = this.LIZ;
                        InterfaceC2307201FCp interfaceC2307201FCp2 = diyPropUploadPicHandler3.p;
                        if (interfaceC2307201FCp2 != null) {
                            interfaceC2307201FCp2.LJ(null, diyPropUploadPicHandler3.B);
                        }
                        this.LIZ.LJIIJ(mediaDataLJIJI, true);
                        DiyPropUploadPicHandler diyPropUploadPicHandler4 = this.LIZ;
                        diyPropUploadPicHandler4.R = ClickContent.PHOTO;
                        diyPropUploadPicHandler4.S = 1;
                        diyPropUploadPicHandler4.T = 0;
                    }
                    this.LIZ.getClass();
                    this.LIZ.LJJII(true);
                    this.LIZ.LJJII(false);
                }

                @Override // X.C1FCJ
                public final void LIZJ(boolean z2, UploadPicData selectData, List<MediaData> mediaList, Map<UploadPicData, Integer> uploadPicDataList) {
                    String unzipPath;
                    Intrinsics.checkNotNullParameter(selectData, "selectData");
                    Intrinsics.checkNotNullParameter(mediaList, "mediaList");
                    Intrinsics.checkNotNullParameter(uploadPicDataList, "uploadPicDataList");
                    DiyPropUploadPicHandler diyPropUploadPicHandler = this.LIZ;
                    diyPropUploadPicHandler.getClass();
                    int selectIndex = 0;
                    UploadPicData uploadPicData = null;
                    if (uploadPicDataList.isEmpty()) {
                        C699690RPw c699690RPw = C699690RPw.LIZIZ;
                        Effect effect = diyPropUploadPicHandler.B;
                        if (effect != null) {
                            unzipPath = effect.getUnzipPath();
                        } else {
                            unzipPath = null;
                        }
                        DiyPropParser.LJIIL(c699690RPw, unzipPath, new Bitmap[0], null, null);
                        diyPropUploadPicHandler.C = null;
                        return;
                    }
                    UploadPicData uploadPicData2 = null;
                    for (UploadPicData uploadPicData3 : uploadPicDataList.keySet()) {
                        if (uploadPicData3.getSelectIndex() > selectIndex) {
                            selectIndex = uploadPicData3.getSelectIndex();
                            uploadPicData2 = uploadPicData3;
                        }
                    }
                    if (uploadPicData2 != null) {
                        uploadPicData2.setMediaSource("media_tray");
                        Effect effect2 = diyPropUploadPicHandler.B;
                        if (effect2 != null) {
                            diyPropUploadPicHandler.LJIIZILJ(effect2, uploadPicData2, null);
                        }
                        uploadPicData = uploadPicData2;
                    }
                    diyPropUploadPicHandler.C = uploadPicData;
                    if (uploadPicData2 != null) {
                        String imgPath = uploadPicData2.getImgPath();
                        if (FileUtils.LIZJ(imgPath)) {
                            Function3<Effect, String, String, Unit> function3 = diyPropUploadPicHandler.o;
                            Effect effect3 = diyPropUploadPicHandler.B;
                            String algorithmImgK = uploadPicData2.getAlgorithmImgK();
                            String str = "";
                            if (algorithmImgK == null) {
                                algorithmImgK = "";
                            }
                            if (imgPath != null) {
                                str = imgPath;
                            }
                            function3.invoke(effect3, algorithmImgK, str);
                            Function1<List<String>, Unit> function1 = diyPropUploadPicHandler.i;
                            if (function1 != null) {
                                Intrinsics.checkNotNull(imgPath);
                                function1.invoke(CollectionsKt__CollectionsJVMKt.listOf(imgPath));
                                diyPropUploadPicHandler.P = true;
                            }
                            ArrayList arrayList = (ArrayList) diyPropUploadPicHandler.L;
                            arrayList.clear();
                            arrayList.addAll(mediaList);
                            diyPropUploadPicHandler.V = "multi_images";
                            Function1<List<MediaData>, Unit> function12 = diyPropUploadPicHandler.h;
                            if (function12 != null) {
                                function12.invoke(diyPropUploadPicHandler.L);
                            }
                        }
                    }
                    diyPropUploadPicHandler.R = ClickContent.PHOTO;
                    diyPropUploadPicHandler.LJJII(true);
                }
            }, false, 49168);
        }
        Effect effect = this.B;
        if (effect != null) {
            Intrinsics.checkNotNull(effect);
            LJJIFFI(effect);
        }
    }

    public final void LJIIJJI(List<MediaData> list) {
        UploadPicData uploadPicData = this.C;
        if (uploadPicData != null) {
            this.f.LIZ("");
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MediaData mediaData = (MediaData) obj;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uploadPicData.getAlgorithmImgK());
                sb.append(i2);
                String strRelease = StringBuilderCache.release(sb);
                mediaData.getClass();
                Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                mediaData.LJIIIZ = strRelease;
                i = i2;
            }
            Function3<Effect, List<MediaData>, List<MediaData>, Unit> function3 = this.l;
            if (function3 != null) {
                function3.invoke(this.B, CollectionsKt___CollectionsKt.toList(this.V0), list);
            }
            Function1<List<String>, Unit> function1 = this.i;
            if (function1 != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MediaData) it.next()).LIZ);
                }
                function1.invoke(arrayList);
                this.P = true;
            }
            ArrayList arrayList2 = (ArrayList) this.L;
            arrayList2.clear();
            arrayList2.addAll(list);
            ArrayList arrayList3 = (ArrayList) this.V0;
            arrayList3.clear();
            arrayList3.addAll(list);
            this.V = "multi_images";
            Function1<List<MediaData>, Unit> function12 = this.h;
            if (function12 != null) {
                function12.invoke(this.L);
            }
        }
    }

    public final void LJIIL(List<MediaData> list) {
        boolean z;
        String str;
        this.C = LJIJ((MediaData) CollectionsKt___CollectionsKt.first((List) list));
        EffectSdkInfo effectSdkInfo = this.K;
        if (effectSdkInfo != null && effectSdkInfo.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (!list.isEmpty()) {
                int i = ((MediaData) CollectionsKt___CollectionsKt.first((List) list)).LIZJ;
                if (i != 1) {
                    if (i == 3) {
                        LJJIIJ((MediaData) CollectionsKt___CollectionsKt.first((List) list));
                        return;
                    }
                    return;
                }
                LJIIJJI(list);
                C1FCM c1fcm = this.D;
                if (c1fcm != null) {
                    c1fcm.LJIIIZ(list);
                }
                this.S = list.size();
                this.T = 0;
                LJJII(false);
                return;
            }
            return;
        }
        if (!(!list.isEmpty())) {
            return;
        }
        int i2 = ((MediaData) CollectionsKt___CollectionsKt.first((List) list)).LIZJ;
        if (i2 != 1) {
            if (i2 != 3) {
                return;
            }
            LJJIIJ((MediaData) CollectionsKt___CollectionsKt.first((List) list));
            return;
        }
        MediaData mediaData = (MediaData) CollectionsKt___CollectionsKt.first((List) list);
        LJIIJ(mediaData, true);
        C1FCM c1fcm2 = this.D;
        if (c1fcm2 != null) {
            c1fcm2.LJIILLIIL();
            if (mediaData != null) {
                str = mediaData.LIZ;
            } else {
                str = null;
            }
            c1fcm2.LJIIJ(str);
        }
        this.S = 1;
        this.T = 0;
        LJJII(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0110 A[PHI: r1
      0x0110: PHI (r1v3 X.0GX3) = (r1v2 X.0GX3), (r1v5 X.0GX3) binds: [B:45:0x0104, B:49:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(int r8) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.types.DiyPropUploadPicHandler.LJJI(int):void");
    }

    public final void LJJIJ(List<? extends MediaModel> list) {
        UploadPicData uploadPicData;
        boolean z;
        int iLIZLLL;
        InterfaceC2307201FCp interfaceC2307201FCp;
        int size;
        MediaData mediaData;
        Integer numValueOf;
        String algorithmImgK;
        String algorithmImgK2;
        String str;
        if (!this.I && !list.isEmpty() && (uploadPicData = this.C) != null) {
            if (!uploadPicData.getAllAlgorithmList().isEmpty() && SetsKt__SetsKt.setOf((Object[]) new Integer[]{2, 3, 0}).contains(Integer.valueOf(uploadPicData.getEffectSdkExtra().getPl().getAlbumFilter())) && this.A) {
                LJJ().LJIIL = true;
                C1FCM c1fcm = this.D;
                if (c1fcm != null) {
                    c1fcm.LJII();
                }
                LJIJJLI().LIZJ(list, uploadPicData);
                return;
            }
            C1FCM c1fcm2 = this.D;
            if (c1fcm2 != null) {
                c1fcm2.LIZIZ();
            }
            C1FCM c1fcm3 = this.D;
            if (c1fcm3 != null && c1fcm3.LIZLLL() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && !C676810QZw.LIZ(this.H)) {
                int size2 = this.H.size();
                ArrayList<MediaData> arrayList = this.f12844t;
                if (arrayList != null) {
                    size = arrayList.size();
                } else {
                    size = 0;
                }
                ArrayList arrayList2 = new ArrayList(size2 + size);
                ArrayList<MediaData> arrayList3 = this.f12844t;
                String str2 = "";
                if (arrayList3 != null) {
                    Iterator<MediaData> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        MediaData next = it.next();
                        UploadPicData uploadPicData2 = new UploadPicData(next.LIZ, "", true);
                        uploadPicData2.setMediaType(3);
                        uploadPicData2.setId(next.LIZLLL);
                        uploadPicData2.setUserName(next.LJ);
                        arrayList2.add(uploadPicData2);
                    }
                }
                Iterator<MediaModel> it2 = this.H.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    MediaModel next2 = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    String fileLocalUriPath = next2.getFileLocalUriPath();
                    Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
                    arrayList2.add(new UploadPicData(fileLocalUriPath, "", true));
                }
                C1FCM c1fcm4 = this.D;
                if (c1fcm4 != null) {
                    c1fcm4.LJIIL(arrayList2);
                }
                if (C676810QZw.LIZIZ(this.f12844t)) {
                    this.U = "giphy";
                    ArrayList<MediaData> arrayList4 = this.f12844t;
                    if (arrayList4 != null) {
                        mediaData = (MediaData) CollectionsKt___CollectionsKt.first((List) arrayList4);
                    } else {
                        mediaData = null;
                    }
                    C1FCM c1fcm5 = this.D;
                    if (c1fcm5 != null) {
                        if (mediaData != null) {
                            str = mediaData.LIZ;
                        } else {
                            str = null;
                        }
                        c1fcm5.LJIIJ(str);
                    }
                    this.C = LJIJ(mediaData);
                    if (mediaData != null && (numValueOf = Integer.valueOf(mediaData.LIZJ)) != null) {
                        if (numValueOf.intValue() == 1) {
                            Function3<Effect, String, String, Unit> function3 = this.f12843m;
                            Effect effect = this.B;
                            UploadPicData uploadPicData3 = this.C;
                            if (uploadPicData3 != null && (algorithmImgK2 = uploadPicData3.getAlgorithmImgK()) != null) {
                                str2 = algorithmImgK2;
                            }
                            function3.invoke(effect, str2, mediaData.LIZ);
                        } else if (numValueOf.intValue() == 3) {
                            Function2<String, MediaData, Unit> function2 = this.n;
                            UploadPicData uploadPicData4 = this.C;
                            if (uploadPicData4 != null && (algorithmImgK = uploadPicData4.getAlgorithmImgK()) != null) {
                                str2 = algorithmImgK;
                            }
                            function2.invoke(str2, mediaData);
                        }
                    }
                }
            }
            this.I = true;
            C1FCM c1fcm6 = this.D;
            if (c1fcm6 != null) {
                c1fcm6.LJI(null);
            }
            C2307291FCy c2307291FCyLJJ = LJJ();
            c2307291FCyLJJ.LJIIL = false;
            C1FCM c1fcm7 = this.D;
            if (c1fcm7 != null) {
                iLIZLLL = c1fcm7.LIZLLL();
            } else {
                iLIZLLL = -1;
            }
            c2307291FCyLJJ.LJII = iLIZLLL;
            c2307291FCyLJJ.LJ = System.currentTimeMillis();
            if (c2307291FCyLJJ.LIZJ() && (interfaceC2307201FCp = this.p) != null) {
                interfaceC2307201FCp.LIZIZ(c2307291FCyLJJ.LIZ());
            }
            c2307291FCyLJJ.LIZIZ();
        }
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, final C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        PermissionUtilsKt.ensureStoragePermission$default(this.b, null, null, null, new ALambdaS575S0200000_50(session, this, 63), 12, null);
        if (C0RPS.LIZ == null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            C1G59.LIZJ(C1339120kqJ.LIZIZ, "DiyPropUploadPicHandler.useSticker, effectPlatform.getCustomizedEffectId");
            C0GU1 c0gu1 = this.v;
            String strLJJLIIIJJIZ = C2316521FfD.LJJLIIIJJIZ();
            Intrinsics.checkNotNullExpressionValue(strLJJLIIIJJIZ, "getAppId(...)");
            c0gu1.LJJIJIIJI(Long.parseLong(strLJJLIIIJJIZ), null, new IEffectPlatformBaseListener<GetCustomizedEffectIDData>() { // from class: X.0RPo
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(GetCustomizedEffectIDData getCustomizedEffectIDData) {
                    GetCustomizedEffectIDData response = getCustomizedEffectIDData;
                    Intrinsics.checkNotNullParameter(response, "response");
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DiyPropUploadPicHandler.useSticker, effectPlatform.getCustomizedEffectId, response.effect_id -> ");
                    sb.append(response.getEffect_id());
                    C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                    String effect_id = response.getEffect_id();
                    C0RPS.LIZ = effect_id;
                    DiyPropUploadPicHandler diyPropUploadPicHandler = this.LIZ;
                    Intrinsics.checkNotNull(effect_id);
                    diyPropUploadPicHandler.LJJIIJZLJL(session, effect_id);
                    DiyPropUploadPicHandler diyPropUploadPicHandler2 = this.LIZ;
                    String effect_id2 = response.getEffect_id();
                    if (effect_id2 == null) {
                        effect_id2 = GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    diyPropUploadPicHandler2.getClass();
                    CreativeMonitorExperiment.LJII("custom_prop_create_id_monitor", new ALambdaS2S2101100_16(1, "", jElapsedRealtime2, effect_id2, diyPropUploadPicHandler2, 1));
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(GetCustomizedEffectIDData getCustomizedEffectIDData, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    String str = exception.LIZIZ;
                    if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                        CreativeStyleToastFactory.LIZJ(this.LIZ.b, exception.LIZIZ);
                    }
                    DiyPropUploadPicHandler diyPropUploadPicHandler = this.LIZ;
                    String str2 = exception.LIZIZ;
                    if (str2 == null) {
                        str2 = "";
                    }
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    diyPropUploadPicHandler.getClass();
                    CreativeMonitorExperiment.LJII("custom_prop_create_id_monitor", new ALambdaS2S2101100_16(0, str2, jElapsedRealtime2, GeckoXAdapter.INVALID_BUCKET_ID, diyPropUploadPicHandler, 1));
                }
            });
            return;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiyPropUploadPicHandler.useSticker, DiyPropDataManager.customizedPropId -> ");
        sb.append(C0RPS.LIZ);
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        String str = C0RPS.LIZ;
        Intrinsics.checkNotNull(str);
        LJJIIJZLJL(session, str);
    }

    public final void LJIIJ(MediaData mediaData, boolean z) {
        String str;
        String algorithmImgK;
        if (mediaData == null) {
            return;
        }
        String str2 = mediaData.LIZ;
        if (FileUtils.LIZJ(str2) && this.C != null) {
            C1FDK c1fdk = this.f;
            String str3 = "";
            if (str2 == null) {
                str = "";
            } else {
                str = str2;
            }
            c1fdk.LIZ(str);
            if (z) {
                Function3<Effect, String, String, Unit> function3 = this.f12843m;
                Effect effect = this.B;
                UploadPicData uploadPicData = this.C;
                if (uploadPicData == null || (algorithmImgK = uploadPicData.getAlgorithmImgK()) == null) {
                    algorithmImgK = "";
                }
                if (str2 != null) {
                    str3 = str2;
                }
                function3.invoke(effect, algorithmImgK, str3);
            }
            Function1<List<String>, Unit> function1 = this.i;
            if (function1 != null) {
                Intrinsics.checkNotNull(str2);
                function1.invoke(CollectionsKt__CollectionsJVMKt.listOf(str2));
                this.P = true;
            }
            ArrayList arrayList = (ArrayList) this.L;
            arrayList.clear();
            arrayList.add(mediaData);
            this.V = "single_image";
            Function1<List<MediaData>, Unit> function12 = this.h;
            if (function12 != null) {
                function12.invoke(this.L);
            }
        }
    }

    public final void LJJIIJZLJL(C700330RSi c700330RSi, String str) {
        String effectId;
        int iHashCode;
        Function1<List<String>, Unit> function1;
        String effectId2 = c700330RSi.LIZ.getEffectId();
        Effect effect = this.B;
        String effectId3 = null;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (!Intrinsics.areEqual(effectId2, effectId)) {
            C1DWT c1dwt = C1DWT.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCustomizedConfig1 return ");
            sb.append(c700330RSi.LIZ.getEffectId());
            sb.append(' ');
            Effect effect2 = this.B;
            if (effect2 != null) {
                effectId3 = effect2.getEffectId();
            }
            sb.append(effectId3);
            ToolsLogUtil.i(c1dwt, StringBuilderCache.release(sb));
            return;
        }
        String strLJII = C2268221DjV.LIZ().LIZ().getFileProvider().LJII("customized_prop");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLJII);
        sb2.append('/');
        sb2.append(this.w.F);
        sb2.append('/');
        sb2.append(str);
        sb2.append('/');
        File file = new File(StringBuilderCache.release(sb2));
        if (!file.exists()) {
            file.mkdirs();
        }
        this.P0 = new C0ROY(C697470RHi.LIZLLL(c700330RSi.LIZ), c700330RSi.LIZ.getEffectId(), str, str, file.getAbsolutePath());
        if (C0RQX.LJIJI(c700330RSi.LIZ) && DiyPropParser.LIZJ(c700330RSi.LIZ)) {
            List<String> listLIZLLL = DiyPropParser.LIZLLL(c700330RSi.LIZ.getUnzipPath());
            if (listLIZLLL != null && (function1 = this.i) != null) {
                function1.invoke(listLIZLLL);
            }
            C0ROY c0roy = this.P0;
            if (c0roy != null) {
                c0roy.LIZIZ = c700330RSi.LIZ.getEffect_source_id();
                c0roy.LIZJ = c700330RSi.LIZ.getEffectId();
            }
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb3 = new StringBuilder("DiyPropUploadPicHandler#useSticker diyPropDataModel:");
        sb3.append(this.P0);
        sb3.append(";diyPropDataModel:");
        C0ROY c0roy2 = this.P0;
        if (c0roy2 != null) {
            iHashCode = c0roy2.hashCode();
        } else {
            iHashCode = 0;
        }
        sb3.append(iHashCode);
        C1G59.LIZJ(c1339120kqJ, sb3.toString());
    }

    public final void LJIIZILJ(Effect effect, UploadPicData uploadPicData, Bundle bundle) {
        String effectId;
        String unzipPath;
        C1FDZ<?, ?>[] c1fdzArrLIZJ;
        T t2;
        boolean z;
        boolean z2;
        String[] strArr;
        String relation;
        boolean z3;
        boolean z4;
        int minCount;
        UIAnnotationAssetUIMoreAlgorithmRequirement uIAnnotationAssetUIMoreAlgorithmRequirement;
        String extra = null;
        if (!uploadPicData.isValid()) {
            if (effect != null) {
                unzipPath = effect.getUnzipPath();
            } else {
                unzipPath = null;
            }
            int maxCount = 1;
            EffectSdkExtra effectSdkExtra = new EffectSdkExtra(new PlDataBean(new ArrayList(), null, null, true, true, 0, 2, 5, -1, -1, -1, -1, 0, 0));
            C2307341FDd c2307341FDdLJIIIZ = DiyPropParser.LJIIIZ(unzipPath);
            if (c2307341FDdLJIIIZ != null && (c1fdzArrLIZJ = c2307341FDdLJIIIZ.LIZJ(UIAnnotationUIType.UIAnnotationUIType_Asset)) != null) {
                int albumFilter = 0;
                C1FDZ<?, ?> c1fdz = c1fdzArrLIZJ[0];
                if ((c1fdz instanceof C1FDX) && c1fdz != null && (t2 = c1fdz.LIZ) != 0) {
                    Intrinsics.checkNotNull(t2);
                    T t3 = t2.LIZ;
                    if (t3 != 0 && ((UIAnnotationAssetUIMore) t3).getNeedGuide()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C701270RVy.LIZJ = z;
                    T t4 = c1fdz.LIZ;
                    Intrinsics.checkNotNull(t4);
                    T t5 = t4.LIZ;
                    if (t5 != 0 && ((UIAnnotationAssetUIMore) t5).getNeedLoading()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C701270RVy.LIZIZ = z2;
                    ArrayList arrayList = new ArrayList();
                    T t6 = c1fdz.LIZ;
                    Intrinsics.checkNotNull(t6);
                    C1FDB c1fdb = ((C1FDN) t6).LIZIZ;
                    if (c1fdb != null) {
                        UIAnnotationAssetUIMoreAlgorithmRequirement uIAnnotationAssetUIMoreAlgorithmRequirement2 = c1fdb.LIZ;
                        if (uIAnnotationAssetUIMoreAlgorithmRequirement2 != null) {
                            EEStdStringVector algs = uIAnnotationAssetUIMoreAlgorithmRequirement2.getAlgs();
                            strArr = new String[algs.size()];
                            algs.toArray(strArr);
                        } else {
                            strArr = new String[0];
                        }
                    } else {
                        strArr = null;
                    }
                    if ((strArr instanceof String[]) && strArr != null) {
                        arrayList.addAll(ArraysKt___ArraysJvmKt.asList(strArr));
                    }
                    T t7 = c1fdz.LIZ;
                    Intrinsics.checkNotNull(t7);
                    C1FDB c1fdb2 = ((C1FDN) t7).LIZIZ;
                    String imgKey = "";
                    if (c1fdb2 != null) {
                        UIAnnotationAssetUIMoreAlgorithmRequirement uIAnnotationAssetUIMoreAlgorithmRequirement3 = c1fdb2.LIZ;
                        if (uIAnnotationAssetUIMoreAlgorithmRequirement3 == null) {
                            relation = "";
                        } else {
                            relation = uIAnnotationAssetUIMoreAlgorithmRequirement3.getRelation();
                        }
                    } else {
                        relation = null;
                    }
                    T t8 = c1fdz.LIZ;
                    Intrinsics.checkNotNull(t8);
                    T t9 = t8.LIZ;
                    if (t9 != 0) {
                        imgKey = ((UIAnnotationAssetUIMore) t9).getImgKey();
                    }
                    T t10 = c1fdz.LIZ;
                    Intrinsics.checkNotNull(t10);
                    T t11 = t10.LIZ;
                    if (t11 != 0 && ((UIAnnotationAssetUIMore) t11).getNeedLoading()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    T t12 = c1fdz.LIZ;
                    Intrinsics.checkNotNull(t12);
                    T t13 = t12.LIZ;
                    if (t13 != 0 && ((UIAnnotationAssetUIMore) t13).getNeedGuide()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    T t14 = c1fdz.LIZ;
                    Intrinsics.checkNotNull(t14);
                    C1FDB c1fdb3 = ((C1FDN) t14).LIZIZ;
                    if (c1fdb3 != null && (uIAnnotationAssetUIMoreAlgorithmRequirement = c1fdb3.LIZ) != null) {
                        albumFilter = uIAnnotationAssetUIMoreAlgorithmRequirement.getAlbumFilter();
                    }
                    T t15 = c1fdz.LIZ;
                    Intrinsics.checkNotNull(t15);
                    T t16 = t15.LIZ;
                    if (t16 != 0) {
                        minCount = ((UIAnnotationAssetUIMore) t16).getMinCount();
                    } else {
                        minCount = 1;
                    }
                    T t17 = c1fdz.LIZ;
                    Intrinsics.checkNotNull(t17);
                    T t18 = t17.LIZ;
                    if (t18 != 0) {
                        maxCount = ((UIAnnotationAssetUIMore) t18).getMaxCount();
                    }
                    effectSdkExtra = new EffectSdkExtra(new PlDataBean(arrayList, relation, imgKey, z3, z4, albumFilter, 2, 5, minCount, maxCount, -1, -1, 0, 0));
                }
            }
            uploadPicData.setEffectSdkExtra(effectSdkExtra);
        }
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        uploadPicData.setStickerId(effectId);
        if (effect != null) {
            extra = effect.getExtra();
        }
        uploadPicData.parseStickerExtra(extra);
    }

    public DiyPropUploadPicHandler(AppCompatActivity activity, ObjectContainer diContainer, InterfaceC688550Qss interfaceC688550Qss, ImageDetectorImpl imageDetector, C0RGW uploadPicStickerListener, C695940RBl photoPackager, Function1 function1, Function1 function12, Function3 function3, C689040Qtf c689040Qtf, Function3 function32, Function3 doAnimateImageToPreview, Function2 doAnimateGiphyGifToPreview, Function3 doAnimateImageInMultiToPreview, DiyPropMobHelper diyPropMobHelper, LiveData urlPrefixLiveData, InterfaceC700130RRo stickerDataManager, C0RL3 c0rl3, Function0 isShowStickerComplianceTips, C0GU1 effectPlatform, ShortVideoContext shortVideoContext, Function1 function13, Function1 function14, C692300Qyv effectManagerInitSuccess, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(imageDetector, "imageDetector");
        Intrinsics.checkNotNullParameter(uploadPicStickerListener, "uploadPicStickerListener");
        Intrinsics.checkNotNullParameter(photoPackager, "photoPackager");
        Intrinsics.checkNotNullParameter(doAnimateImageToPreview, "doAnimateImageToPreview");
        Intrinsics.checkNotNullParameter(doAnimateGiphyGifToPreview, "doAnimateGiphyGifToPreview");
        Intrinsics.checkNotNullParameter(doAnimateImageInMultiToPreview, "doAnimateImageInMultiToPreview");
        Intrinsics.checkNotNullParameter(urlPrefixLiveData, "urlPrefixLiveData");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(isShowStickerComplianceTips, "isShowStickerComplianceTips");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(effectManagerInitSuccess, "effectManagerInitSuccess");
        this.b = activity;
        this.c = diContainer;
        this.d = interfaceC688550Qss;
        this.e = imageDetector;
        this.f = uploadPicStickerListener;
        this.g = photoPackager;
        this.h = function1;
        this.i = function12;
        this.j = function3;
        this.k = c689040Qtf;
        this.l = function32;
        this.f12843m = doAnimateImageToPreview;
        this.n = doAnimateGiphyGifToPreview;
        this.o = doAnimateImageInMultiToPreview;
        this.p = diyPropMobHelper;
        this.q = stickerDataManager;
        this.r = c0rl3;
        this.s = null;
        this.f12844t = null;
        this.u = isShowStickerComplianceTips;
        this.v = effectPlatform;
        this.w = shortVideoContext;
        this.x = function13;
        this.y = function14;
        this.z = effectManagerInitSuccess;
        this.A = z;
        this.C = new UploadPicData();
        this.H = new ArrayList<>();
        System.currentTimeMillis();
        this.L = new ArrayList();
        this.M = 2;
        this.N = 5;
        this.f12840O = true;
        this.Q = new ArrayList();
        this.R = ClickContent.DEFAULT;
        this.U = "";
        this.V = "default";
        this.W = true;
        this.f12841X = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 302));
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(LJIJJ());
        QmiHandler.setName2(handlerC285110Azi, "DiyPropUploadPicHandler_<init>_safeHandler");
        this.f12842Y = handlerC285110Azi;
        this.Z = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(553));
        this.H0 = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 304));
        this.L0 = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 301));
        this.V0 = new ArrayList();
        LJIJJ().getLifecycle().addObserver(this);
        ((LiveData) ((DiyPropUploadPicViewModel) C0R63.LIZJ(diContainer, activity).get(DiyPropUploadPicViewModel.class)).a.getValue()).observe(LJIJJ(), new AObjectS185S0100000_50(this, 35));
        urlPrefixLiveData.observe(LJIJJ(), new Observer() { // from class: X.0RW0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                List<String> list = (List) obj;
                if (list != null && !list.isEmpty()) {
                    Intrinsics.checkNotNullParameter(list, "<set-?>");
                    C701270RVy.LIZ = list;
                }
            }
        });
    }
}
