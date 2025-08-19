package com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker;

import X.AbstractC1827210xXY;
import X.C0GR4;
import X.C0GX3;
import X.C0RGW;
import X.C0RL1;
import X.C0ROB;
import X.C0RPW;
import X.C0RQX;
import X.C1876060yoL;
import X.C1DWT;
import X.C1FCH;
import X.C1FCM;
import X.C1FCQ;
import X.C1FCR;
import X.C1FD3;
import X.C1FD4;
import X.C1FD8;
import X.C1FDG;
import X.C1FDK;
import X.C2307211FCq;
import X.C2307271FCw;
import X.C2307291FCy;
import X.C676810QZw;
import X.C689040Qtf;
import X.C694510R5y;
import X.C695930RBk;
import X.C699860RQn;
import X.C700330RSi;
import X.C701270RVy;
import X.HandlerC285110Azi;
import X.InterfaceC2307201FCp;
import X.InterfaceC688550Qss;
import X.InterfaceC700130RRo;
import X.InterfaceC701250RVw;
import Y.AObjectS185S0100000_50;
import Y.AObjectS293S0100000_50;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detector.ImageDetectorImpl;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent$uploadPicStickerPresenter$2$1;
import com.ss.android.ugc.aweme.sticker.mob.impl.AVUploadPicStickerMobHelper;
import com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener;
import com.ss.android.ugc.aweme.sticker.presenter.handler.mob.ClickContent;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerARPresenter;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.aweme.sticker.utils.PermissionUtilsKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.vivo.push.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class UploadPicStickerARPresenter extends AbstractC1827210xXY implements C0ROB, ByteXGenericLifecycleObserver {
    public static boolean o3;
    public final Function1<Effect, EffectSdkInfo> A;
    public final boolean B;
    public final boolean C;
    public int C1;
    public final Lazy C2;
    public final Function1<Boolean, Unit> D;
    public final Function3<List<MediaData>, Boolean, String, Unit> E;
    public final Function0<Boolean> F;
    public final boolean G;
    public final Lazy G2;
    public final boolean H;
    public boolean H0;
    public String H1;
    public final C2307271FCw H2;
    public final boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final Function1<Effect, Boolean> f12850J;
    public final Function0<String> K;
    public final boolean L;
    public boolean L0;
    public String L1;
    public final boolean M;
    public final boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final boolean f12851O;
    public final boolean P;
    public EffectSdkInfo P0;
    public boolean P1;
    public final Lazy P2;
    public final boolean Q;
    public final Function1<Effect, Unit> R;
    public final Function1<Effect, String> S;
    public Effect T;
    public boolean T1;
    public final Lazy T2;
    public UploadPicData U;
    public C1FCM V;
    public final List<MediaData> V0;
    public String V1;
    public final Lazy V2;
    public final ArrayList<MediaModel> W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f12852X;

    /* renamed from: Y, reason: collision with root package name */
    public String f12853Y;
    public long Z;
    public final FragmentActivity b;
    public int b1;
    public Function3<? super Effect, ? super Boolean, ? super Boolean, Integer> b2;
    public final ObjectContainer c;
    public final LifecycleOwner d;
    public final C0GX3 e;
    public final C1FD8 f;
    public final C1FDK g;
    public int g1;
    public Function1<? super Integer, Unit> g2;
    public final InterfaceC701250RVw h;
    public final C1FCQ i;
    public final Function1<List<MediaData>, Unit> j;
    public final Function1<List<String>, Unit> k;
    public final Function2<Long, String, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function3<Effect, Handler, DialogInterface.OnDismissListener, Dialog> f12854m;
    public final C689040Qtf<Boolean> n;
    public final Function1<List<MediaData>, Unit> o;
    public final Function3<Effect, List<MediaData>, List<MediaData>, Unit> p;
    public boolean p1;
    public boolean p2;
    public final Function3<Effect, String, MediaData, Unit> q;
    public final Function4<Effect, List<MediaData>, String, Boolean, Unit> r;
    public final Function3<Effect, String, MediaData, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC2307201FCp f12855t;
    public final InterfaceC700130RRo u;
    public boolean u1;
    public boolean u2;
    public final C1FDG v;
    public final List<UploadPicData> v1;
    public boolean v2;
    public final Function0<Boolean> w;
    public final ArrayList<MediaData> x;
    public ClickContent x1;
    public long x2;
    public final Function0<Boolean> y;
    public int y1;
    public final HandlerC285110Azi y2;
    public final Function1<Effect, Boolean> z;

    public UploadPicStickerARPresenter() {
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
        return this.H0;
    }

    public final C1FD3 LJIJJ() {
        return (C1FD3) this.P2.getValue();
    }

    public final C2307291FCy LJIJJLI() {
        return (C2307291FCy) this.G2.getValue();
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJJIIZ() {
        this.H0 = false;
        C1FCM c1fcm = this.V;
        if (c1fcm != null) {
            c1fcm.LJ();
        }
    }

    public final void clearUploadPicStickerData() {
        LJIILJJIL(true);
        this.W.clear();
        LJJIIJ();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        C1FCM c1fcm = this.V;
        if (c1fcm != null) {
            c1fcm.LJJI = true;
            c1fcm.LJJ.dismiss();
        }
    }

    public final boolean LJIILIIL() {
        Effect effect = this.T;
        if (effect == null || !this.f12850J.invoke(effect).booleanValue()) {
            return false;
        }
        C1FCM c1fcm = this.V;
        if (c1fcm != null) {
            c1fcm.LJIILIIL(false);
        }
        this.H0 = false;
        return true;
    }

    @Override // X.C0RQ2
    public final void LJ() {
        String effectId;
        this.H0 = false;
        C1FCM c1fcm = this.V;
        if (c1fcm != null) {
            c1fcm.LJ();
            c1fcm.LJIIJJI(null, true);
        }
        LJIILJJIL(false);
        Effect effect = this.T;
        if (effect != null && (effectId = effect.getEffectId()) != null) {
            LJIJJ().Nh(effectId);
        }
    }

    public final void LJIIIIZZ() {
        if (!this.v1.isEmpty()) {
            Iterator it = ((ArrayList) this.v1).iterator();
            while (it.hasNext()) {
                UploadPicData uploadPicData = (UploadPicData) it.next();
                C1FCM c1fcm = this.V;
                if (c1fcm != null) {
                    c1fcm.LIZ(uploadPicData);
                }
            }
            ((ArrayList) this.v1).clear();
        }
    }

    public final void LJJII() {
        C1FCM c1fcm;
        C1FCM c1fcm2;
        String imgPath;
        if (!this.C || (c1fcm = this.V) == null || c1fcm.LIZLLL() <= 0) {
            return;
        }
        if (Intrinsics.areEqual(this.L1, "multi_images")) {
            C1FCM c1fcm3 = this.V;
            if (c1fcm3 != null) {
                c1fcm3.LJIIIZ(this.V0);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(this.L1, "default") || (c1fcm2 = this.V) == null) {
            return;
        }
        UploadPicData uploadPicData = this.U;
        if (uploadPicData != null) {
            imgPath = uploadPicData.getImgPath();
        } else {
            imgPath = null;
        }
        c1fcm2.LJIIJ(imgPath);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LJIILJJIL(false);
        this.W.clear();
        LJIJJ().destory();
        C701270RVy.LIZIZ = true;
        C0GX3 c0gx3 = this.e;
        if (c0gx3 == null) {
            KeyEventDispatcher.Component component = this.b;
            if (!(component instanceof C0GX3) || (c0gx3 = (C0GX3) component) == null) {
                return;
            }
        }
        c0gx3.X((C0GR4) this.T2.getValue());
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJIL() {
        C1FCM c1fcm;
        if (!LJIILIIL() && Intrinsics.areEqual(this.u.getCurrentEffect(), this.T) && this.T != null && (c1fcm = this.V) != null) {
            this.H0 = true;
            c1fcm.LJIILJJIL(o3, this.P0, null);
            if (C676810QZw.LIZ(this.W)) {
                LJIJJ().LIZIZ();
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.W);
            LJJIIJZLJL(arrayList);
        }
    }

    public final void LJJIIJ() {
        String effectId;
        int iLJFF;
        Boolean boolInvoke;
        if (LJIILIIL()) {
            return;
        }
        ToolsLogUtil.i(C1DWT.LIZIZ, "aigc_unify", "showScanImgListView");
        C1FCM c1fcm = this.V;
        if (c1fcm != null) {
            if (this.I && !this.p2 && c1fcm.LIZ.getWindowVisibility() != 0) {
                return;
            }
            this.H0 = true;
            EffectSdkInfo effectSdkInfo = this.P0;
            String effectId2 = null;
            if (effectSdkInfo != null) {
                Function0<Boolean> function0 = this.w;
                if (function0 != null) {
                    boolInvoke = function0.invoke();
                } else {
                    boolInvoke = null;
                }
                effectSdkInfo.LJ = boolInvoke;
            }
            boolean z = o3;
            EffectSdkInfo effectSdkInfo2 = this.P0;
            Effect effect = this.T;
            if (effect != null) {
                effectId2 = effect.getEffectId();
            }
            c1fcm.LJIILJJIL(z, effectSdkInfo2, effectId2);
            C2307291FCy c2307291FCyLJIJJLI = LJIJJLI();
            c2307291FCyLJIJJLI.LIZIZ();
            c2307291FCyLJIJJLI.LIZ = "pic";
            Effect effect2 = this.T;
            if (effect2 == null || (effectId = effect2.getEffectId()) == null) {
                effectId = "";
            }
            c2307291FCyLJIJJLI.LJIIJ = effectId;
            c2307291FCyLJIJJLI.LIZIZ = System.currentTimeMillis();
            InterfaceC2307201FCp interfaceC2307201FCp = this.f12855t;
            if (interfaceC2307201FCp != null) {
                iLJFF = interfaceC2307201FCp.LJFF();
            } else {
                iLJFF = -1;
            }
            c2307291FCyLJIJJLI.LJI = iLJFF;
            if (C676810QZw.LIZ(this.W)) {
                LJIJJ().LIZIZ();
                LJIJJLI().LJIIIIZZ = false;
                return;
            }
            LJIJJLI().LJIIIIZZ = true;
            LJIJJLI().LIZLLL = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.W);
            LJJIIJZLJL(arrayList);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJI(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        o3 = false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJII(StickerViewStateListener.AnimateState state) {
        Effect effect;
        InterfaceC2307201FCp interfaceC2307201FCp;
        Intrinsics.checkNotNullParameter(state, "state");
        o3 = true;
        if (state == StickerViewStateListener.AnimateState.AFTER_ANIMATE && (effect = this.T) != null) {
            if (this.H0) {
                C1FCM c1fcm = this.V;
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
            LJJIIJ();
        }
    }

    public final void LJJIII(MediaData mediaData) {
        String str;
        LJIIIZ(mediaData);
        C1FCM c1fcm = this.V;
        if (c1fcm != null) {
            c1fcm.LJIILLIIL();
            if (mediaData != null) {
                str = mediaData.LIZ;
            } else {
                str = null;
            }
            c1fcm.LJIIJ(str);
        }
        InterfaceC2307201FCp interfaceC2307201FCp = this.f12855t;
        if (interfaceC2307201FCp != null) {
            UploadPicData uploadPicData = this.U;
            if (uploadPicData != null) {
                uploadPicData.getId();
            }
            UploadPicData uploadPicData2 = this.U;
            if (uploadPicData2 != null) {
                uploadPicData2.getStickerId();
            }
            interfaceC2307201FCp.LIZ("giphy_tab");
        }
        this.y1 = 0;
        this.C1 = 1;
        LJJIFFI(false);
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        EffectSdkInfo effectSdkInfoLIZIZ;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(session.LIZ, "<this>");
        Effect sticker = session.LIZ;
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        boolean z = true;
        if (C0RQX.LJIJJLI(sticker) && !C0RQX.LJIJI(sticker)) {
            return false;
        }
        if (this.z.invoke(session.LIZ).booleanValue()) {
            effectSdkInfoLIZIZ = this.A.invoke(session.LIZ);
        } else {
            Effect effect = session.LIZ;
            if (this.p == null) {
                z = false;
            }
            effectSdkInfoLIZIZ = C701270RVy.LIZIZ(effect, z);
        }
        this.P0 = effectSdkInfoLIZIZ;
        if (effectSdkInfoLIZIZ == null) {
            return false;
        }
        return effectSdkInfoLIZIZ.LIZ;
    }

    public final void LJIIIZ(MediaData mediaData) {
        String algorithmImgK;
        String str = null;
        if (mediaData != null) {
            str = mediaData.LIZ;
        }
        if (FileUtils.LIZJ(str) && this.U != null) {
            C1FDK c1fdk = this.g;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            c1fdk.LIZ(str);
            Function3<Effect, String, MediaData, Unit> function3 = this.s;
            Effect effect = this.T;
            UploadPicData uploadPicData = this.U;
            if (uploadPicData != null && (algorithmImgK = uploadPicData.getAlgorithmImgK()) != null) {
                str2 = algorithmImgK;
            }
            Intrinsics.checkNotNull(mediaData);
            function3.invoke(effect, str2, mediaData);
            C1FCM c1fcm = this.V;
            if (c1fcm != null) {
                C1FCH c1fch = c1fcm.LJIL;
                c1fch.LLLLIL();
                c1fch.notifyDataSetChanged();
                View viewLIZJ = c1fcm.LIZJ();
                if (viewLIZJ != null) {
                    viewLIZJ.setAlpha(0.4f);
                }
            }
            this.L1 = "gif_mode";
            this.L0 = false;
        }
    }

    public final void LJIIJ(MediaData mediaData) {
        boolean z;
        String algorithmImgK;
        String str;
        if (mediaData == null) {
            return;
        }
        String str2 = mediaData.LIZ;
        if (FileUtils.LIZJ(str2) && this.U != null) {
            Effect effect = this.T;
            if (effect != null && (C699860RQn.LJIILJJIL(effect.getExtra(), "is_avatar") || C699860RQn.LJIILJJIL(effect.getSdkExtra(), "is_avatar"))) {
                z = true;
            } else {
                z = false;
            }
            String str3 = "";
            if (!z) {
                C1FDK c1fdk = this.g;
                if (str2 == null) {
                    str = "";
                } else {
                    str = str2;
                }
                c1fdk.LIZ(str);
            }
            Function3<Effect, String, MediaData, Unit> function3 = this.q;
            Effect effect2 = this.T;
            UploadPicData uploadPicData = this.U;
            if (uploadPicData != null && (algorithmImgK = uploadPicData.getAlgorithmImgK()) != null) {
                str3 = algorithmImgK;
            }
            function3.invoke(effect2, str3, mediaData);
            Function1<List<String>, Unit> function1 = this.k;
            if (function1 != null) {
                Intrinsics.checkNotNull(str2);
                function1.invoke(CollectionsKt__CollectionsJVMKt.listOf(str2));
                this.u1 = true;
            }
            ArrayList arrayList = (ArrayList) this.V0;
            arrayList.clear();
            arrayList.add(mediaData);
            this.L1 = "single_image";
            this.L0 = true;
            Function1<List<MediaData>, Unit> function12 = this.j;
            if (function12 != null) {
                function12.invoke(this.V0);
            }
        }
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
                    return new MediaData(i, i2, j, i2, imgPath, str, userName, mediaSource, uploadPicData.getMimeType(), 384);
                }
                return null;
            }
            String imgPath2 = uploadPicData.getImgPath();
            if (imgPath2 == null) {
                imgPath2 = "";
            }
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
            return new MediaData(1, uploadPicData.getWidth(), 0L, uploadPicData.getHeight(), imgPath2, id2, str, mediaSource2, uploadPicData.getMimeType());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(com.ss.android.ugc.effectmanager.effect.model.Effect r6) {
        /*
            r5 = this;
            X.1FCM r2 = r5.V
            if (r2 == 0) goto La
            r1 = 0
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r5.T
            r2.LJIIJJI(r0, r1)
        La:
            kotlin.jvm.functions.Function3<com.ss.android.ugc.effectmanager.effect.model.Effect, android.os.Handler, android.content.DialogInterface$OnDismissListener, android.app.Dialog> r3 = r5.f12854m
            if (r3 == 0) goto L58
            androidx.fragment.app.FragmentActivity r0 = r5.b
            boolean r0 = r0.isFinishing()
            if (r0 == 0) goto L28
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L18:
            if (r0 == 0) goto L58
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L58
            X.1FCM r0 = r5.V
            if (r0 == 0) goto L27
            r0.LJ()
        L27:
            return
        L28:
            X.0Azi r2 = r5.y2
            Y.ADListenerS729S0100000_50 r1 = new Y.ADListenerS729S0100000_50
            r0 = 1
            r1.<init>(r5, r0)
            java.lang.Object r1 = r3.invoke(r6, r2, r1)
            android.app.Dialog r1 = (android.app.Dialog) r1
            if (r1 == 0) goto L55
            androidx.fragment.app.FragmentActivity r0 = r5.b
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L55
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(r1)     // Catch: java.lang.Exception -> L46
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L46
            goto L18
        L46:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.st.ty.ar.upl9.upl42"
            java.lang.String r2 = "sgudi"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L55:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L18
        L58:
            r5.LJJIIJ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerARPresenter.LJJI(com.ss.android.ugc.effectmanager.effect.model.Effect):void");
    }

    public final void LJJIFFI(boolean z) {
        if (z) {
            Effect effect = this.T;
            if (effect != null) {
                String strName = this.x1.name();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = strName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                new C1876060yoL(effect, lowerCase, this.H1);
            }
        } else {
            Effect effect2 = this.T;
            if (effect2 != null) {
                String strName2 = this.x1.name();
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String lowerCase2 = strName2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                new C1876060yoL(effect2, lowerCase2, this.H1, String.valueOf(this.y1), String.valueOf(this.C1));
            }
        }
        this.x1 = ClickContent.DEFAULT;
        this.y1 = 0;
        this.C1 = 0;
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LIZIZ(View stickerView) {
        View viewLIZ;
        boolean z;
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        ViewStubCompat viewStubCompat = (ViewStubCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.zbn);
        if (viewStubCompat != null && (viewLIZ = viewStubCompat.LIZ()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.ohw);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id._2p1_res_0x7f0aba91);
            this.u.LJIIZILJ();
            if (this.u.LJII()) {
                z = true;
            } else {
                z = false;
            }
            C1FCM c1fcm = new C1FCM(viewLIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, z, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.i2f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.i2f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.i2g), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.i2g), (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.pld), this.y, this.b, this.f12855t, (C2307211FCq) this.V2.getValue(), this.B, 32784);
            Function3<? super Effect, ? super Boolean, ? super Boolean, Integer> function3 = this.b2;
            if (function3 != null) {
                c1fcm.LJIJJLI = function3;
            }
            this.V = c1fcm;
        }
        Effect effect = this.T;
        if (effect != null) {
            Intrinsics.checkNotNull(effect);
            LJJI(effect);
        }
    }

    public final void LJIILJJIL(boolean z) {
        String effectId;
        String algorithmImgK;
        C1FD3 c1fd3LJIJJ = LJIJJ();
        Effect effect = this.T;
        String str = "";
        if (effect == null || (effectId = effect.getEffectId()) == null) {
            effectId = "";
        }
        c1fd3LJIJJ.Nh(effectId);
        if (!this.Q) {
            LJIJJ().LIZ();
        }
        LJIILL(this.G, this.H);
        if (!this.V0.isEmpty()) {
            if (C0RQX.LJIL(this.T)) {
                Function4<Effect, List<MediaData>, String, Boolean, Unit> function4 = this.r;
                Effect effect2 = this.T;
                List<MediaData> list = CollectionsKt___CollectionsKt.toList(this.V0);
                UploadPicData uploadPicData = this.U;
                if (uploadPicData != null && (algorithmImgK = uploadPicData.getAlgorithmImgK()) != null) {
                    str = algorithmImgK;
                }
                function4.invoke(effect2, list, str, Boolean.FALSE);
            } else {
                Function3<Effect, List<MediaData>, List<MediaData>, Unit> function3 = this.p;
                if (function3 != null) {
                    function3.invoke(this.T, CollectionsKt___CollectionsKt.toList(this.V0), CollectionsKt__CollectionsKt.emptyList());
                }
            }
        }
        this.f12852X = false;
        this.u1 = false;
        C1FCM c1fcm = this.V;
        if (c1fcm != null) {
            c1fcm.LJI("clear_data");
            c1fcm.LIZIZ();
        }
        if (!z) {
            this.U = null;
            this.T = null;
        }
        C1FCQ c1fcq = this.i;
        if (c1fcq != null) {
            c1fcq.LIZIZ();
        }
        ((ArrayList) this.V0).clear();
        Function1<List<MediaData>, Unit> function1 = this.j;
        if (function1 != null) {
            function1.invoke(CollectionsKt__CollectionsKt.emptyList());
        }
        this.L1 = "default";
        this.V1 = null;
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
                uploadPicData.setMimeType(mediaData.LJI);
                uploadPicData.setWidth(mediaData.LJII);
                uploadPicData.setHeight(mediaData.LJIIIIZZ);
                uploadPicData.setUserName(mediaData.LJ);
                uploadPicData.setMediaSource(mediaData.LJFF);
                uploadPicData.setId(mediaData.LIZLLL);
                Effect effect = this.T;
                if (effect != null && (effectId2 = effect.getEffectId()) != null) {
                    str = effectId2;
                }
                uploadPicData.setStickerId(str);
                Effect effect2 = this.T;
                if (effect2 != null) {
                    LJIIZILJ(effect2, uploadPicData, null);
                }
            } else if (numValueOf.intValue() == 3) {
                uploadPicData = new UploadPicData(mediaData.LIZ, "", true);
                uploadPicData.setMediaType(3);
                uploadPicData.setUserName(mediaData.LJ);
                uploadPicData.setMediaSource(mediaData.LJFF);
                uploadPicData.setId(mediaData.LIZLLL);
                Effect effect3 = this.T;
                if (effect3 != null && (effectId = effect3.getEffectId()) != null) {
                    str = effectId;
                }
                uploadPicData.setStickerId(str);
                Effect effect4 = this.T;
                if (effect4 != null) {
                    LJIIZILJ(effect4, uploadPicData, null);
                    return uploadPicData;
                }
            }
            return uploadPicData;
        }
        return null;
    }

    public final void LJJIIJZLJL(List<? extends MediaModel> list) {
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
        C1FCM c1fcm;
        if (!this.f12852X && !list.isEmpty() && (uploadPicData = this.U) != null) {
            if (!uploadPicData.getAllAlgorithmList().isEmpty() && SetsKt__SetsKt.setOf((Object[]) new Integer[]{2, 3, 0}).contains(Integer.valueOf(uploadPicData.getEffectSdkExtra().getPl().getAlbumFilter())) && this.L) {
                LJIJJLI().LJIIL = true;
                LJIJJLI().LJIIIZ = false;
                C1FCM c1fcm2 = this.V;
                if (c1fcm2 != null) {
                    c1fcm2.LJII();
                }
                LJIJJ().LIZJ(list, uploadPicData);
                return;
            }
            if (this.C && (c1fcm = this.V) != null) {
                c1fcm.LIZIZ();
            }
            C1FCM c1fcm3 = this.V;
            if (c1fcm3 != null && c1fcm3.LIZLLL() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && !C676810QZw.LIZ(this.W)) {
                int size2 = this.W.size();
                ArrayList<MediaData> arrayList = this.x;
                if (arrayList != null) {
                    size = arrayList.size();
                } else {
                    size = 0;
                }
                ArrayList arrayList2 = new ArrayList(size2 + size);
                ArrayList<MediaData> arrayList3 = this.x;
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
                Iterator<MediaModel> it2 = this.W.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    MediaModel next2 = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    MediaModel mediaModel = next2;
                    String fileLocalUriPath = mediaModel.getFileLocalUriPath();
                    Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
                    UploadPicData uploadPicData3 = new UploadPicData(fileLocalUriPath, "", true);
                    uploadPicData3.setMimeType(mediaModel.getMimeType());
                    uploadPicData3.setWidth(mediaModel.getWidth());
                    uploadPicData3.setHeight(mediaModel.getHeight());
                    arrayList2.add(uploadPicData3);
                }
                C1FCM c1fcm4 = this.V;
                if (c1fcm4 != null) {
                    c1fcm4.LJIIL(arrayList2);
                }
                if (C676810QZw.LIZIZ(this.x)) {
                    this.H1 = "giphy";
                    ArrayList<MediaData> arrayList4 = this.x;
                    if (arrayList4 != null) {
                        mediaData = (MediaData) CollectionsKt___CollectionsKt.first((List) arrayList4);
                    } else {
                        mediaData = null;
                    }
                    C1FCM c1fcm5 = this.V;
                    if (c1fcm5 != null) {
                        if (mediaData != null) {
                            str = mediaData.LIZ;
                        } else {
                            str = null;
                        }
                        c1fcm5.LJIIJ(str);
                    }
                    this.U = LJIJ(mediaData);
                    if (mediaData != null && (numValueOf = Integer.valueOf(mediaData.LIZJ)) != null) {
                        if (numValueOf.intValue() == 1) {
                            Function3<Effect, String, MediaData, Unit> function3 = this.q;
                            Effect effect = this.T;
                            UploadPicData uploadPicData4 = this.U;
                            if (uploadPicData4 != null && (algorithmImgK2 = uploadPicData4.getAlgorithmImgK()) != null) {
                                str2 = algorithmImgK2;
                            }
                            function3.invoke(effect, str2, mediaData);
                            this.L1 = "single_image";
                        } else if (numValueOf.intValue() == 3) {
                            Function3<Effect, String, MediaData, Unit> function32 = this.s;
                            Effect effect2 = this.T;
                            UploadPicData uploadPicData5 = this.U;
                            if (uploadPicData5 != null && (algorithmImgK = uploadPicData5.getAlgorithmImgK()) != null) {
                                str2 = algorithmImgK;
                            }
                            function32.invoke(effect2, str2, mediaData);
                            this.L1 = "gif_mode";
                        }
                    }
                }
            }
            this.f12852X = true;
            C1FCM c1fcm6 = this.V;
            if (c1fcm6 != null) {
                c1fcm6.LJI(null);
            }
            C2307291FCy c2307291FCyLJIJJLI = LJIJJLI();
            c2307291FCyLJIJJLI.LJIIL = false;
            C1FCM c1fcm7 = this.V;
            if (c1fcm7 != null) {
                iLIZLLL = c1fcm7.LIZLLL();
            } else {
                iLIZLLL = -1;
            }
            c2307291FCyLJIJJLI.LJII = iLIZLLL;
            c2307291FCyLJIJJLI.LJ = System.currentTimeMillis();
            if (c2307291FCyLJIJJLI.LIZJ() && (interfaceC2307201FCp = this.f12855t) != null) {
                interfaceC2307201FCp.LIZIZ(c2307291FCyLJIJJLI.LIZ());
            }
            c2307291FCyLJIJJLI.LIZIZ();
        }
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        PermissionUtilsKt.ensureStoragePermission$default(this.b, null, Boolean.valueOf(!C0RQX.LJII(session.LIZ)), null, new ALambdaS575S0200000_50(this, session, 67), 8, null);
    }

    public final void LJIILL(boolean z, boolean z2) {
        UploadPicData uploadPicData = this.U;
        if (uploadPicData != null) {
            Integer numValueOf = Integer.valueOf(uploadPicData.getMediaType());
            String str = "";
            if (numValueOf != null) {
                if (numValueOf.intValue() == 1) {
                    if (!z) {
                        Function3<Effect, String, MediaData, Unit> function3 = this.q;
                        Effect effect = this.T;
                        String algorithmImgK = uploadPicData.getAlgorithmImgK();
                        if (algorithmImgK != null) {
                            str = algorithmImgK;
                        }
                        int i = 1;
                        String str2 = null;
                        int i2 = 0;
                        function3.invoke(effect, str, new MediaData(i, i2, 0L, i2, "", str2, str2, str2, str2, BuildConfig.VERSION_CODE));
                    }
                } else if (numValueOf.intValue() == 3 && !z2) {
                    Function3<Effect, String, MediaData, Unit> function32 = this.s;
                    Effect effect2 = this.T;
                    String algorithmImgK2 = uploadPicData.getAlgorithmImgK();
                    if (algorithmImgK2 != null) {
                        str = algorithmImgK2;
                    }
                    int i3 = 3;
                    String str3 = null;
                    int i4 = 0;
                    function32.invoke(effect2, str, new MediaData(i3, i4, 0L, i4, "", str3, str3, str3, str3, BuildConfig.VERSION_CODE));
                }
            }
            this.L1 = "default";
        }
    }

    public final void LJIIL(String str, List list) {
        boolean z;
        boolean z2;
        this.U = LJIJ((MediaData) CollectionsKt___CollectionsKt.first(list));
        Function3<List<MediaData>, Boolean, String, Unit> function3 = this.E;
        if (function3 != null) {
            if (list.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            function3.invoke(list, Boolean.valueOf(z2), "album");
        }
        EffectSdkInfo effectSdkInfo = this.P0;
        if (effectSdkInfo != null && effectSdkInfo.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        String str2 = null;
        if (z) {
            if (!list.isEmpty()) {
                int i = ((MediaData) CollectionsKt___CollectionsKt.first(list)).LIZJ;
                if (i != 1) {
                    if (i == 3) {
                        LJJIII((MediaData) CollectionsKt___CollectionsKt.first(list));
                        return;
                    }
                    return;
                }
                if (str == null) {
                    if (C0RQX.LJIL(this.T)) {
                        str = "pitaya_from_album";
                    } else {
                        str = null;
                    }
                }
                LJIIJJI(str, list);
                C1FCM c1fcm = this.V;
                if (c1fcm != null) {
                    c1fcm.LJIIIZ(list);
                }
                this.y1 = list.size();
                this.C1 = 0;
                LJJIFFI(false);
                return;
            }
            return;
        }
        if (!(!list.isEmpty())) {
            return;
        }
        int i2 = ((MediaData) CollectionsKt___CollectionsKt.first(list)).LIZJ;
        if (i2 != 1) {
            if (i2 != 3) {
                return;
            }
            LJJIII((MediaData) CollectionsKt___CollectionsKt.first(list));
            return;
        }
        MediaData mediaData = (MediaData) CollectionsKt___CollectionsKt.first(list);
        LJIIJ(mediaData);
        C1FCM c1fcm2 = this.V;
        if (c1fcm2 != null) {
            c1fcm2.LJIILLIIL();
            if (mediaData != null) {
                str2 = mediaData.LIZ;
            }
            c1fcm2.LJIIJ(str2);
        }
        this.y1 = 1;
        this.C1 = 0;
        LJJIFFI(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(java.lang.String r8, java.util.List r9) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerARPresenter.LJIIJJI(java.lang.String, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0156 A[PHI: r1
      0x0156: PHI (r1v14 X.0GX3) = (r1v13 X.0GX3), (r1v16 X.0GX3) binds: [B:76:0x014a, B:80:0x0154] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b5 A[PHI: r1
      0x01b5: PHI (r1v9 X.0GX3) = (r1v8 X.0GX3), (r1v11 X.0GX3) binds: [B:88:0x01a9, B:92:0x01b3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(int r17, java.lang.Boolean r18) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerARPresenter.LJJ(int, java.lang.Boolean):void");
    }

    public final void LJIIZILJ(Effect effect, UploadPicData uploadPicData, Bundle bundle) {
        String effectId;
        String string;
        if (!uploadPicData.isValid()) {
            if (effect != null) {
                uploadPicData.parseAlgorithm(effect.getSdkExtra(), effect.getUnzipPath());
            }
            C701270RVy.LIZJ = uploadPicData.getEffectSdkExtra().getPl().getGuide();
            C701270RVy.LIZIZ = uploadPicData.getEffectSdkExtra().getPl().getLoading();
        }
        String extra = null;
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
        if (bundle != null && (string = bundle.getString("green_screen_kit_image_path")) != null) {
            uploadPicData.setImgPath(string);
            this.P1 = true;
        }
    }

    @Override // X.C0ROB
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        boolean z;
        EffectSdkInfo effectSdkInfo = this.P0;
        if (effectSdkInfo != null && effectSdkInfo.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        if ((i == 31 || i == 30) && !z) {
            LiveData liveData = (LiveData) ((UploadPicStickerMessageModule) this.C2.getValue()).a.getValue();
            Intrinsics.checkNotNull(str);
            liveData.postValue(new C1FCR(i, str));
        }
    }

    /* JADX WARN: Type inference failed for: r0v64, types: [X.1FCw] */
    public UploadPicStickerARPresenter(AppCompatActivity activity, ObjectContainer objectContainer, LifecycleOwner lifecycleOwner, InterfaceC688550Qss interfaceC688550Qss, ImageDetectorImpl imageDetector, C0RGW uploadPicStickerListener, C0RPW mobHelper, C695930RBk photoPackager, RecordStickerLogicComponent$uploadPicStickerPresenter$2$1 recordStickerLogicComponent$uploadPicStickerPresenter$2$1, Function1 function1, Function1 function12, Function2 function2, Function3 function3, C689040Qtf c689040Qtf, C694510R5y c694510R5y, C694510R5y c694510R5y2, Function1 function13, Function3 function32, Function3 doAnimateImageToPreview, Function4 doAnimatePitayaImageToPreview, Function3 doAnimateGiphyGifToPreview, AVUploadPicStickerMobHelper aVUploadPicStickerMobHelper, LiveData urlPrefixLiveData, InterfaceC700130RRo stickerDataManager, C0RL1 c0rl1, Function0 isShowStickerComplianceTips, Function1 function14, Function3 function33, Function0 aigcSyncEffectClearData, boolean z, boolean z2, boolean z3, Function1 alwaysHideUploadBar, Function0 aiCreationDebugImagePathProvider, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, Function1 function15, Function1 function16) {
        AFLambdaS362S0000000_9 isTemplateEffect = AFLambdaS362S0000000_9.get$arr$(433);
        AFLambdaS410S0000000_50 templateGetSdkInfo = AFLambdaS410S0000000_50.get$arr$(88);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(imageDetector, "imageDetector");
        Intrinsics.checkNotNullParameter(uploadPicStickerListener, "uploadPicStickerListener");
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        Intrinsics.checkNotNullParameter(photoPackager, "photoPackager");
        Intrinsics.checkNotNullParameter(doAnimateImageToPreview, "doAnimateImageToPreview");
        Intrinsics.checkNotNullParameter(doAnimatePitayaImageToPreview, "doAnimatePitayaImageToPreview");
        Intrinsics.checkNotNullParameter(doAnimateGiphyGifToPreview, "doAnimateGiphyGifToPreview");
        Intrinsics.checkNotNullParameter(urlPrefixLiveData, "urlPrefixLiveData");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(isShowStickerComplianceTips, "isShowStickerComplianceTips");
        Intrinsics.checkNotNullParameter(isTemplateEffect, "isTemplateEffect");
        Intrinsics.checkNotNullParameter(templateGetSdkInfo, "templateGetSdkInfo");
        Intrinsics.checkNotNullParameter(aigcSyncEffectClearData, "aigcSyncEffectClearData");
        Intrinsics.checkNotNullParameter(alwaysHideUploadBar, "alwaysHideUploadBar");
        Intrinsics.checkNotNullParameter(aiCreationDebugImagePathProvider, "aiCreationDebugImagePathProvider");
        this.b = activity;
        this.c = objectContainer;
        this.d = lifecycleOwner;
        this.e = interfaceC688550Qss;
        this.f = imageDetector;
        this.g = uploadPicStickerListener;
        this.h = photoPackager;
        this.i = recordStickerLogicComponent$uploadPicStickerPresenter$2$1;
        this.j = function1;
        this.k = function12;
        this.l = function2;
        this.f12854m = function3;
        this.n = c689040Qtf;
        this.o = function13;
        this.p = function32;
        this.q = doAnimateImageToPreview;
        this.r = doAnimatePitayaImageToPreview;
        this.s = doAnimateGiphyGifToPreview;
        this.f12855t = aVUploadPicStickerMobHelper;
        this.u = stickerDataManager;
        this.v = c0rl1;
        this.w = null;
        this.x = null;
        this.y = isShowStickerComplianceTips;
        this.z = isTemplateEffect;
        this.A = templateGetSdkInfo;
        this.B = false;
        this.C = true;
        this.D = function14;
        this.E = function33;
        this.F = aigcSyncEffectClearData;
        this.G = z;
        this.H = z2;
        this.I = z3;
        this.f12850J = alwaysHideUploadBar;
        this.K = aiCreationDebugImagePathProvider;
        this.L = z4;
        this.M = z5;
        this.N = z6;
        this.f12851O = z7;
        this.P = z8;
        this.Q = z9;
        this.R = function15;
        this.S = function16;
        this.U = new UploadPicData();
        this.W = new ArrayList<>();
        this.Z = System.currentTimeMillis();
        this.V0 = new ArrayList();
        this.b1 = 2;
        this.g1 = 5;
        this.p1 = true;
        this.v1 = new ArrayList();
        this.x1 = ClickContent.DEFAULT;
        this.H1 = "";
        this.L1 = "default";
        this.p2 = true;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(lifecycleOwner);
        QmiHandler.setName2(handlerC285110Azi, "UploadPicStickerARPresenter_<init>_safeHandler");
        this.y2 = handlerC285110Azi;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 315));
        this.C2 = lazy;
        this.G2 = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(556));
        this.H2 = new C1FD4() { // from class: X.1FCw
            @Override // X.C1FD4
            public final void LIZLLL() {
                int iLIZLLL;
                InterfaceC2307201FCp interfaceC2307201FCp;
                this.LIZ.LJIIIIZZ();
                C2307291FCy c2307291FCyLJIJJLI = this.LIZ.LJIJJLI();
                UploadPicStickerARPresenter uploadPicStickerARPresenter = this.LIZ;
                C1FCM c1fcm = uploadPicStickerARPresenter.V;
                if (c1fcm != null) {
                    iLIZLLL = c1fcm.LIZLLL();
                } else {
                    iLIZLLL = -1;
                }
                c2307291FCyLJIJJLI.LJII = iLIZLLL;
                c2307291FCyLJIJJLI.LJ = System.currentTimeMillis();
                if (c2307291FCyLJIJJLI.LIZJ() && (interfaceC2307201FCp = uploadPicStickerARPresenter.f12855t) != null) {
                    interfaceC2307201FCp.LIZIZ(c2307291FCyLJIJJLI.LIZ());
                }
                c2307291FCyLJIJJLI.LIZIZ();
                UploadPicStickerARPresenter uploadPicStickerARPresenter2 = this.LIZ;
                uploadPicStickerARPresenter2.p1 = true;
                uploadPicStickerARPresenter2.f12852X = true;
                C1FCM c1fcm2 = uploadPicStickerARPresenter2.V;
                if (c1fcm2 != null) {
                    c1fcm2.LJI(null);
                }
                this.LIZ.LJJII();
            }

            @Override // X.C1FD4
            public final void LIZ(String stickerId) {
                Intrinsics.checkNotNullParameter(stickerId, "stickerId");
                this.LIZ.LJIJJLI().LIZIZ();
                this.LIZ.p1 = true;
            }

            @Override // X.C1FD4
            public final void LIZJ(List<? extends MediaModel> imgList) {
                Intrinsics.checkNotNullParameter(imgList, "imgList");
                C1DWT c1dwt = C1DWT.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("photoListCallback, imgList.size = ");
                sb.append(imgList.size());
                ToolsLogUtil.i(c1dwt, "aigc_unify", StringBuilderCache.release(sb));
                if (!imgList.isEmpty()) {
                    this.LIZ.LJIJJLI().LIZLLL = System.currentTimeMillis();
                    this.LIZ.W.addAll(imgList);
                    this.LIZ.LJJIIJZLJL(imgList);
                    this.LIZ.LJJII();
                    return;
                }
                UploadPicStickerARPresenter uploadPicStickerARPresenter = this.LIZ;
                uploadPicStickerARPresenter.f12852X = true;
                C1FCM c1fcm = uploadPicStickerARPresenter.V;
                if (c1fcm != null) {
                    c1fcm.LJI(null);
                }
                this.LIZ.LJIJJLI().getClass();
                this.LIZ.LJIJJLI().LIZIZ();
            }

            @Override // X.C1FD4
            public final void LIZIZ(UploadPicData uploadPicData) {
                C1FCM c1fcm;
                String effectId;
                C1FCM c1fcm2;
                String effectId2;
                UploadPicStickerARPresenter uploadPicStickerARPresenter = this.LIZ;
                if (uploadPicStickerARPresenter.p1) {
                    uploadPicStickerARPresenter.x2 = SystemClock.uptimeMillis();
                    this.LIZ.LJIJJLI().LJFF = System.currentTimeMillis();
                    this.LIZ.p1 = false;
                }
                if (uploadPicData.getValid() && !TextUtils.isEmpty(uploadPicData.getStickerId())) {
                    String stickerId = uploadPicData.getStickerId();
                    Effect effect = this.LIZ.T;
                    if (effect != null) {
                        effectId2 = effect.getEffectId();
                    } else {
                        effectId2 = null;
                    }
                    if (Intrinsics.areEqual(stickerId, effectId2)) {
                        C1FCM c1fcm3 = this.LIZ.V;
                        if (c1fcm3 != null) {
                            c1fcm3.LIZ(uploadPicData);
                            return;
                        }
                        return;
                    }
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                UploadPicStickerARPresenter uploadPicStickerARPresenter2 = this.LIZ;
                if (jUptimeMillis - uploadPicStickerARPresenter2.x2 < 5000) {
                    int i = uploadPicStickerARPresenter2.b1;
                    int i2 = uploadPicStickerARPresenter2.g1;
                    int faceNum = uploadPicData.getFaceNum();
                    if (i <= faceNum && faceNum <= i2) {
                        Effect effect2 = this.LIZ.T;
                        if (effect2 == null || (effectId = effect2.getEffectId()) == null) {
                            effectId = "";
                        }
                        if (!TextUtils.isEmpty(uploadPicData.getStickerId()) && Intrinsics.areEqual(uploadPicData.getStickerId(), effectId) && (c1fcm2 = this.LIZ.V) != null) {
                            c1fcm2.LIZ(uploadPicData);
                            return;
                        }
                        return;
                    }
                    if (uploadPicData.getFaceNum() <= 0) {
                        return;
                    }
                    ((ArrayList) this.LIZ.v1).add(uploadPicData);
                    return;
                }
                uploadPicStickerARPresenter2.LJIIIIZZ();
                if (uploadPicData.getFaceNum() <= 0 || (c1fcm = this.LIZ.V) == null) {
                    return;
                }
                c1fcm.LIZ(uploadPicData);
            }
        };
        this.P2 = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 314));
        this.T2 = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 309));
        this.V2 = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 316));
        lifecycleOwner.getLifecycle().addObserver(this);
        ((UploadPicStickerMessageModule) lazy.getValue()).Yk1().observe(lifecycleOwner, new AObjectS185S0100000_50(this, 33));
        if (C701270RVy.LIZIZ) {
            ((LiveData) ((UploadPicStickerMessageModule) lazy.getValue()).a.getValue()).observe(lifecycleOwner, new AObjectS185S0100000_50(this, 34));
        }
        urlPrefixLiveData.observe(lifecycleOwner, new Observer() { // from class: X.0RVz
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                List<String> list = (List) obj;
                if (list != null && !list.isEmpty()) {
                    Intrinsics.checkNotNullParameter(list, "<set-?>");
                    C701270RVy.LIZ = list;
                }
            }
        });
        if (c694510R5y != null) {
            c694510R5y.observe(lifecycleOwner, new AObjectS293S0100000_50(this, 5));
        }
        if (c694510R5y2 != null) {
            c694510R5y2.observe(lifecycleOwner, new AObjectS293S0100000_50(this, 6));
        }
    }
}
