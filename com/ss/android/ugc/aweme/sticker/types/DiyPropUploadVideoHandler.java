package com.ss.android.ugc.aweme.sticker.types;

import X.C08VT;
import X.C0GR4;
import X.C0GU1;
import X.C0GX3;
import X.C0RGW;
import X.C0RL2;
import X.C0RL5;
import X.C0RL6;
import X.C0RL9;
import X.C0ROB;
import X.C0ROY;
import X.C0RPS;
import X.C0RPV;
import X.C0RQ2;
import X.C0RQX;
import X.C1339120kqJ;
import X.C1DWT;
import X.C1FCJ;
import X.C1FCM;
import X.C1FD6;
import X.C1FD7;
import X.C1FD9;
import X.C1FDA;
import X.C1FDB;
import X.C1FDD;
import X.C1FDG;
import X.C1FDH;
import X.C1FDK;
import X.C1FDN;
import X.C1FDX;
import X.C1FDZ;
import X.C1G59;
import X.C2268221DjV;
import X.C2307291FCy;
import X.C2307341FDd;
import X.C2316521FfD;
import X.C414580G7h;
import X.C678090Qc0;
import X.C692300Qyv;
import X.C697470RHi;
import X.C700330RSi;
import X.InterfaceC1826580xWX;
import X.InterfaceC688550Qss;
import X.InterfaceC700130RRo;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.effecteditor.swig.EEStdStringToStringUnorderedMapList;
import com.bytedance.ies.effecteditor.swig.UIAnnotationAssetUIMoreAlgorithmRequirement;
import com.bytedance.ies.effecteditor.swig.UIAnnotationUIType;
import com.bytedance.ies.nle.editor_jni.NLEAIMattingType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.FixRecordTabDisappear;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadVideoHandler;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.EffectSdkInfo;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.aweme.sticker.utils.PermissionUtilsKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.GetCustomizedEffectIDData;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS272S0300000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS83S2100000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class DiyPropUploadVideoHandler extends C0RQ2 implements StickerViewStateListener, InterfaceC1826580xWX, C0ROB, ByteXGenericLifecycleObserver {
    public int A;
    public EffectSdkInfo B;
    public EEStdStringToStringUnorderedMapList C;
    public int[] D;
    public int[] E;
    public C0ROY F;
    public String G;
    public String H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f12845J;
    public final Lazy K;
    public final Lazy L;
    public final FragmentActivity b;
    public final ObjectContainer c;
    public final InterfaceC700130RRo d;
    public final ShortVideoContext e;
    public final C0GX3 f;
    public final C1FDK g;
    public final Function1<List<String>, Unit> h;
    public final C1FDD i;
    public final C1FD7 j;
    public final C1FD9 k;
    public final C1FDA l;

    /* renamed from: m, reason: collision with root package name */
    public final C1FDG f12846m;
    public final C1FDH n;
    public final IEffectController o;
    public final C0GU1 p;
    public final Function1<Effect, Boolean> q;
    public final Function1<Effect, Unit> r;
    public final C692300Qyv<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public String f12847t;
    public C1FCM u;
    public boolean v;
    public Effect w;
    public boolean x;
    public final List<String> y;
    public final Lazy z;

    public DiyPropUploadVideoHandler() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJIILLIIL() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC1826580xWX
    public final boolean isShow() {
        return this.v;
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJJIIZ() {
        this.v = false;
        C1FCM c1fcm = this.u;
        if (c1fcm != null) {
            c1fcm.LJ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        C0GX3 c0gx3 = this.f;
        if (c0gx3 == null) {
            KeyEventDispatcher.Component component = this.b;
            if (!(component instanceof C0GX3) || (c0gx3 = (C0GX3) component) == null) {
                return;
            }
        }
        c0gx3.X((C0GR4) this.L.getValue());
    }

    @Override // X.C0RQ2
    public final void LJ() {
        Effect effect = this.w;
        if (effect != null) {
            this.o.setRenderCacheString(effect.getUnzipPath(), "");
        }
        this.w = null;
        this.D = null;
        this.E = null;
        this.f12847t = "";
        C1FCM c1fcm = this.u;
        if (c1fcm != null) {
            c1fcm.LJIILLIIL();
        }
        LJJIIZ();
        this.F = null;
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJIL() {
        C1FCM c1fcm;
        if (Intrinsics.areEqual(this.d.getCurrentEffect(), this.w) && this.w != null && (c1fcm = this.u) != null) {
            this.v = true;
            c1fcm.LJIILJJIL(this.x, null, null);
            if (true ^ ((ArrayList) this.y).isEmpty()) {
                c1fcm.LJIILLIIL.scrollToPosition(0);
            }
        }
    }

    public final void LJIIIZ() {
        String effectId;
        C1FCM c1fcm;
        if (!FixRecordTabDisappear.LIZ() || this.f12845J || ((c1fcm = this.u) != null && c1fcm.LIZ.getWindowVisibility() == 0)) {
            LJIL();
            C2307291FCy c2307291FCy = (C2307291FCy) this.z.getValue();
            c2307291FCy.LIZIZ();
            c2307291FCy.LIZ = UGCMonitor.TYPE_VIDEO;
            c2307291FCy.LIZIZ = System.currentTimeMillis();
            Effect effect = this.w;
            if (effect == null || (effectId = effect.getEffectId()) == null) {
                effectId = "";
            }
            c2307291FCy.LJIIJ = effectId;
            c2307291FCy.LJI = this.j.LIZJ();
            C1FD7 c1fd7 = this.j;
            c1fd7.LJ(c1fd7.LIZJ(), new DiyPropUploadVideoHandler$initBar$2(this));
        }
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return LJIIIIZZ(session.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJI(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.x = false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJII(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.x = true;
        if (state == StickerViewStateListener.AnimateState.AFTER_ANIMATE && this.w != null && !this.v) {
            LJIIIZ();
        }
    }

    public final void LJIIJ(boolean z) {
        String str;
        if (this.A == 0) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "album";
        }
        if (z) {
            Effect effect = this.w;
            if (effect != null) {
                this.i.LIZIZ(FaceStickerBean.sCurPropSource, effect, str);
                return;
            }
            return;
        }
        Effect effect2 = this.w;
        if (effect2 != null) {
            this.i.LIZ(FaceStickerBean.sCurPropSource, effect2, str);
        }
        this.A = 0;
    }

    public static NLEAIMattingType LJIIL(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1835023819:
                if (!str.equals("HeadSeg")) {
                    return null;
                }
                return NLEAIMattingType.TYPE_HEAD;
            case 2181757:
                if (!str.equals("Face")) {
                    return null;
                }
                return NLEAIMattingType.MATTING_TYPE_FACE;
            case 793911227:
                if (!str.equals("Portrait")) {
                    return null;
                }
                return NLEAIMattingType.MATTING_TYPE_PORTRAIT;
            case 2004916682:
                if (!str.equals("Saliency")) {
                    return null;
                }
                return NLEAIMattingType.MATTING_TYPE_SCRIPT_SALIENCY;
            default:
                return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LIZIZ(View stickerView) {
        Effect effect;
        View viewLIZ;
        boolean z;
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        ViewStubCompat viewStubCompat = (ViewStubCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.y_8_res_0x7f0aa4f6);
        if (viewStubCompat != null && (viewLIZ = viewStubCompat.LIZ()) != null) {
            this.d.LJIIZILJ();
            if (this.d.LJII()) {
                z = true;
            } else {
                z = false;
            }
            this.u = new C1FCM(viewLIZ, null, null, z, null, null, null, null, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(stickerView, R.id.pld), null, this.b, null, new C1FCJ() { // from class: X.1FCu
                @Override // X.C1FCJ
                public final void LIZ() {
                }

                @Override // X.C1FCJ
                public final void LIZJ(boolean z2, UploadPicData selectData, List<MediaData> mediaList, Map<UploadPicData, Integer> uploadPicDataList) {
                    Intrinsics.checkNotNullParameter(selectData, "selectData");
                    Intrinsics.checkNotNullParameter(mediaList, "mediaList");
                    Intrinsics.checkNotNullParameter(uploadPicDataList, "uploadPicDataList");
                }

                @Override // X.C1FCJ
                public final void LJFF() {
                }

                @Override // X.C1FCJ
                public final void LJI(List<MediaData> imageList) {
                    Intrinsics.checkNotNullParameter(imageList, "imageList");
                }

                @Override // X.C1FCJ
                public final void LJJLIIIJLLLLLLLZ() {
                    DiyPropUploadVideoHandler diyPropUploadVideoHandler = this.LIZ;
                    Function1<Effect, Unit> function1 = diyPropUploadVideoHandler.r;
                    if (function1 != null) {
                        function1.invoke(diyPropUploadVideoHandler.w);
                    }
                }

                @Override // X.C1FCJ
                public final void LIZLLL() {
                    DiyPropUploadVideoHandler diyPropUploadVideoHandler = this.LIZ;
                    diyPropUploadVideoHandler.getClass();
                    diyPropUploadVideoHandler.f12847t = "";
                    DiyPropUploadVideoHandler diyPropUploadVideoHandler2 = this.LIZ;
                    if (diyPropUploadVideoHandler2.w != null) {
                        ThreadExtensionKt.LIZIZ(new ALambdaS83S2100000_50(diyPropUploadVideoHandler2, (String) null, (String) null, 4));
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:40:0x00ca A[PHI: r1
                  0x00ca: PHI (r1v2 X.0GX3) = (r1v1 X.0GX3), (r1v6 X.0GX3) binds: [B:35:0x00be, B:39:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.C1FCJ
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(boolean r13) {
                    /*
                        Method dump skipped, instructions count: 267
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2307251FCu.LIZIZ(boolean):void");
                }

                @Override // X.C1FCJ
                public final void LJ(UploadPicData uploadPicData, C1FCK c1fck) {
                    if (uploadPicData != null) {
                        DiyPropUploadVideoHandler diyPropUploadVideoHandler = this.LIZ;
                        diyPropUploadVideoHandler.n.LIZ(uploadPicData.toMediaModel(), new ALambdaS272S0300000_50(c1fck, uploadPicData, diyPropUploadVideoHandler, 21), new ALambdaS934S0100000_50(c1fck, 237));
                    }
                }
            }, false, 50678);
        }
        if (C414580G7h.LIZ && (effect = this.w) != null && LJIIIIZZ(effect) && this.w != null && !this.v) {
            LJIIIZ();
        }
    }

    public final boolean LJIIIIZZ(Effect effect) {
        C1FDZ c1fdz;
        C1FDN c1fdn;
        C1FDB c1fdb;
        UIAnnotationAssetUIMoreAlgorithmRequirement uIAnnotationAssetUIMoreAlgorithmRequirement;
        UIAnnotationAssetUIMoreAlgorithmRequirement uIAnnotationAssetUIMoreAlgorithmRequirement2;
        C1FDZ<?, ?>[] c1fdzArrLIZJ;
        if (!C0RQX.LJIJJLI(effect) && (!C0RQX.LJIJI(effect) || !DiyPropParser.LIZJ(effect))) {
            return false;
        }
        this.B = DiyPropParser.LJIIJ(effect.getUnzipPath(), false);
        C2307341FDd c2307341FDdLJIIIZ = DiyPropParser.LJIIIZ(effect.getUnzipPath());
        EEStdStringToStringUnorderedMapList algPreprocess = null;
        if (c2307341FDdLJIIIZ != null && (c1fdzArrLIZJ = c2307341FDdLJIIIZ.LIZJ(UIAnnotationUIType.UIAnnotationUIType_Asset)) != null) {
            c1fdz = (C1FDZ) ArraysKt___ArraysKt.firstOrNull(c1fdzArrLIZJ);
        } else {
            c1fdz = null;
        }
        if ((c1fdz instanceof C1FDX) && c1fdz != null && (c1fdn = (C1FDN) c1fdz.LIZ) != null && (c1fdb = c1fdn.LIZIZ) != null && (uIAnnotationAssetUIMoreAlgorithmRequirement = c1fdb.LIZ) != null && uIAnnotationAssetUIMoreAlgorithmRequirement.getNeedAlgPreprocess() && (uIAnnotationAssetUIMoreAlgorithmRequirement2 = c1fdb.LIZ) != null) {
            algPreprocess = uIAnnotationAssetUIMoreAlgorithmRequirement2.getAlgPreprocess();
        }
        this.C = algPreprocess;
        EffectSdkInfo effectSdkInfo = this.B;
        if (effectSdkInfo == null) {
            return false;
        }
        return effectSdkInfo.LJFF;
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, final C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        PermissionUtilsKt.ensureStoragePermission$default(this.b, null, null, null, new ALambdaS575S0200000_50(this, session, 64), 12, null);
        if (C0RPS.LIZ == null) {
            C1G59.LIZJ(C1339120kqJ.LIZIZ, "DiyPropUploadPicHandler.useSticker, effectPlatform.getCustomizedEffectId");
            C0GU1 c0gu1 = this.p;
            String strLJJLIIIJJIZ = C2316521FfD.LJJLIIIJJIZ();
            Intrinsics.checkNotNullExpressionValue(strLJJLIIIJJIZ, "getAppId(...)");
            c0gu1.LJJIJIIJI(Long.parseLong(strLJJLIIIJJIZ), null, new IEffectPlatformBaseListener<GetCustomizedEffectIDData>() { // from class: X.0RPp
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(GetCustomizedEffectIDData getCustomizedEffectIDData) {
                    GetCustomizedEffectIDData response = getCustomizedEffectIDData;
                    Intrinsics.checkNotNullParameter(response, "response");
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DiyPropUploadVideoHandler.useSticker, effectPlatform.getCustomizedEffectId, response.effect_id -> ");
                    sb.append(response.getEffect_id());
                    C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                    String effect_id = response.getEffect_id();
                    C0RPS.LIZ = effect_id;
                    DiyPropUploadVideoHandler diyPropUploadVideoHandler = this.LIZ;
                    Intrinsics.checkNotNull(effect_id);
                    diyPropUploadVideoHandler.LJIILIIL(session, effect_id);
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(GetCustomizedEffectIDData getCustomizedEffectIDData, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    String str = exception.LIZIZ;
                    if (str != null) {
                        StringsKt__StringsKt.isBlank(str);
                    }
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
        LJIILIIL(session, str);
    }

    public final void LJIILIIL(C700330RSi c700330RSi, String str) {
        String effectId;
        Function1<List<String>, Unit> function1;
        String effectId2 = c700330RSi.LIZ.getEffectId();
        Effect effect = this.w;
        String effectId3 = null;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (!Intrinsics.areEqual(effectId2, effectId)) {
            C1DWT c1dwt = C1DWT.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCustomizedConfig2 return ");
            sb.append(c700330RSi.LIZ.getEffectId());
            sb.append(' ');
            Effect effect2 = this.w;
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
        sb2.append(this.e.F);
        sb2.append('/');
        sb2.append(str);
        sb2.append('/');
        File file = new File(StringBuilderCache.release(sb2));
        if (!file.exists()) {
            file.mkdirs();
        }
        this.F = new C0ROY(C697470RHi.LIZLLL(c700330RSi.LIZ), c700330RSi.LIZ.getEffectId(), str, str, file.getAbsolutePath());
        if (C0RQX.LJIJI(c700330RSi.LIZ) && DiyPropParser.LIZJ(c700330RSi.LIZ)) {
            List<String> listLJFF = DiyPropParser.LJFF(c700330RSi.LIZ.getUnzipPath());
            if (listLJFF != null && (function1 = this.h) != null) {
                function1.invoke(listLJFF);
            }
            C0ROY c0roy = this.F;
            if (c0roy != null) {
                c0roy.LIZIZ = c700330RSi.LIZ.getEffect_source_id();
                c0roy.LIZJ = c700330RSi.LIZ.getEffectId();
            }
        }
    }

    @Override // X.C0ROB
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        if (i == 17 && i2 == 9 && i3 == 3 && this.w != null && this.f12847t.length() > 0) {
            ThreadExtensionKt.LIZIZ(new ALambdaS83S2100000_50(this, this.G, this.H, 4));
        }
    }

    public final void LJIIJJI(int i, int i2, Intent intent, Function1<? super Intent, C0RL9> function1) {
        if (i == 10002) {
            C1FDG c1fdg = this.f12846m;
            if (c1fdg != null) {
                c1fdg.LIZ();
            }
            if (i2 == -1 && intent != null) {
                C0RL9 c0rl9Invoke = function1.invoke(intent);
                final String str = c0rl9Invoke.LIZ;
                final String str2 = c0rl9Invoke.LIZIZ;
                String str3 = c0rl9Invoke.LIZJ;
                if (str3 != null) {
                    this.f12847t = str3;
                }
                this.G = str;
                this.H = str2;
                this.I = intent.getLongExtra("startTime", 0L);
                this.s.observe((LifecycleOwner) this.K.getValue(), new C08VT<Boolean>() { // from class: X.1FD2
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                            DiyPropUploadVideoHandler diyPropUploadVideoHandler = this.a;
                            String str4 = str;
                            String str5 = str2;
                            diyPropUploadVideoHandler.getClass();
                            ThreadExtensionKt.LIZIZ(new ALambdaS83S2100000_50(diyPropUploadVideoHandler, str4, str5, 4));
                            this.a.s.LIZ(this);
                        }
                    }
                });
                C1FDK c1fdk = this.g;
                if (str == null) {
                    str = "";
                }
                c1fdk.LIZ(str);
            }
            if (((ArrayList) this.y).contains(this.f12847t)) {
                C1FCM c1fcm = this.u;
                if (c1fcm != null) {
                    c1fcm.LJIIJ(this.f12847t);
                }
            } else {
                C1FCM c1fcm2 = this.u;
                if (c1fcm2 != null) {
                    c1fcm2.LJIILLIIL();
                }
            }
            LJIIJ(false);
        }
    }

    public DiyPropUploadVideoHandler(AppCompatActivity activity, ObjectContainer diContainer, InterfaceC700130RRo stickerDataManager, ShortVideoContext shortVideoContext, InterfaceC688550Qss interfaceC688550Qss, C0RGW uploadPicStickerListener, Function1 function1, C0RPV mobHelper, C678090Qc0 mediaLoader, C0RL5 choosePhotoPackager, C0RL6 cutVideoPackager, C0RL2 c0rl2, IEffectController effectProcessor, C0GU1 effectPlatform, Function1 function12, Function1 function13, C692300Qyv effectManagerInitSuccess) {
        C1FD6 uploadStickerChecker = C1FD6.LIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(uploadPicStickerListener, "uploadPicStickerListener");
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        Intrinsics.checkNotNullParameter(mediaLoader, "mediaLoader");
        Intrinsics.checkNotNullParameter(choosePhotoPackager, "choosePhotoPackager");
        Intrinsics.checkNotNullParameter(cutVideoPackager, "cutVideoPackager");
        Intrinsics.checkNotNullParameter(uploadStickerChecker, "uploadStickerChecker");
        Intrinsics.checkNotNullParameter(effectProcessor, "effectProcessor");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(effectManagerInitSuccess, "effectManagerInitSuccess");
        this.b = activity;
        this.c = diContainer;
        this.d = stickerDataManager;
        this.e = shortVideoContext;
        this.f = interfaceC688550Qss;
        this.g = uploadPicStickerListener;
        this.h = function1;
        this.i = mobHelper;
        this.j = mediaLoader;
        this.k = choosePhotoPackager;
        this.l = cutVideoPackager;
        this.f12846m = c0rl2;
        this.n = uploadStickerChecker;
        this.o = effectProcessor;
        this.p = effectPlatform;
        this.q = function12;
        this.r = function13;
        this.s = effectManagerInitSuccess;
        this.f12847t = "";
        this.y = new ArrayList();
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(554));
        this.f12845J = true;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 307));
        this.K = lazy;
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 305));
        ((LifecycleOwner) lazy.getValue()).getLifecycle().addObserver(this);
    }
}
