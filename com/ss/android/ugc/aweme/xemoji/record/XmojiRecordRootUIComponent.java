package com.ss.android.ugc.aweme.xemoji.record;

import X.C0R03;
import X.C0RKP;
import X.C0RKQ;
import X.C0RKR;
import X.C0RKT;
import X.C1339120kqJ;
import X.C1G59;
import X.C692300Qyv;
import X.InterfaceC383470Ety;
import X.InterfaceC687550QrG;
import X.InterfaceC694420R5p;
import X.InterfaceC698210RKe;
import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.als.UIRootComponent;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.wrap.ASSimpleFaceDetectInfo;
import com.ss.android.ugc.asve.wrap.ASSimpleFaceInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.im.service.service.IImEmojiService;
import com.ss.android.ugc.aweme.services.external.IXEmojiService;
import com.ss.android.ugc.aweme.xemoji.record.XmojiRecordRootUIComponent;
import com.ss.android.ugc.aweme.xemoji.record.ui.XmojiFaceMainScene;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class XmojiRecordRootUIComponent extends UIRootComponent<InterfaceC694420R5p> implements InterfaceC694420R5p {
    public final InterfaceC687550QrG a;
    public final AIEmojiRouteParam b;
    public final XmojiRecordRootUIComponent c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;
    public boolean g;
    public final Lazy h;
    public final Lazy i;
    public final C0RKR j;

    @Override // X.InterfaceC694420R5p
    public final void Ee1() {
    }

    @Override // com.bytedance.als.UIRootComponent
    public final int layoutId() {
        return R.layout.__res_0x7f0d4516;
    }

    @Override // X.InterfaceC694420R5p
    public final void setTopMargin(boolean z) {
    }

    @Override // com.bytedance.als.UIRootComponent
    public final int viewId() {
        return R.id.vo4;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    public final C692300Qyv<C0RKT> s0() {
        return (C692300Qyv) this.d.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.a.CN().observe(this, new AObjectS286S0100000_16(this, 580));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.a.l0().getEffectController().LJJI(this.j);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        if (this.f) {
            this.a.l0().getEffectController().LJJLIIIJJI(this.j);
            this.f = false;
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (this.g && !this.f) {
            this.a.l0().getEffectController().LJJLIIIJJI(this.j);
            this.f = true;
        }
    }

    @Override // com.bytedance.als.UIRootComponent
    public final void buildUIComponents() throws Resources.NotFoundException {
        UIRootComponent.data$default(this, this, null, AFLambdaS371S0000000_16.get$arr$(497), 1, null);
        UIRootComponent.attach$default(this, this, null, new ALambdaS900S0100000_16(this, 1179), 1, null);
        ObjectContainer objectContainerLJFF = AlsDSLKt.LIZLLL(getContainerGroupScene()).LJFF();
        Intrinsics.checkNotNull(objectContainerLJFF);
        if (objectContainerLJFF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("objectContainer");
            objectContainerLJFF = null;
        }
        ((C0R03) objectContainerLJFF.LJII(null, C0R03.class)).t5(false);
        getContainerGroupScene().add(R.id.vo4, new XmojiFaceMainScene(getDiContainer(), new C692300Qyv(Boolean.FALSE), s0(), (C692300Qyv) this.e.getValue()), "XEmojiFaceUIScene");
        this.g = true;
        if (!this.f) {
            this.a.l0().getEffectController().LJJLIIIJJI(this.j);
            this.f = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0RKR] */
    public XmojiRecordRootUIComponent(ObjectContainer diContainer) {
        super(diContainer, null);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = (InterfaceC687550QrG) getDiContainer().LJII(null, InterfaceC687550QrG.class);
        this.b = (AIEmojiRouteParam) getDiContainer().LJIILIIL(null, AIEmojiRouteParam.class);
        this.c = this;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(814));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(816));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(533));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(532));
        this.j = new InterfaceC698210RKe() { // from class: X.0RKR
            @Override // X.InterfaceC698210RKe
            public final void LIZ(ASSimpleFaceInfo[] aSSimpleFaceInfoArr, ASSimpleFaceDetectInfo[] aSSimpleFaceDetectInfoArr) {
                RectF rectF;
                ASSimpleFaceInfo aSSimpleFaceInfo;
                AIEmojiRouteParam aIEmojiRouteParam;
                if (aSSimpleFaceDetectInfoArr != null && aSSimpleFaceDetectInfoArr.length != 0) {
                    if (aSSimpleFaceInfoArr != null && (aSSimpleFaceInfo = (ASSimpleFaceInfo) ArraysKt___ArraysKt.firstOrNull(aSSimpleFaceInfoArr)) != null && (aIEmojiRouteParam = this.LIZ.b) != null) {
                        aIEmojiRouteParam.setMaleProb(aSSimpleFaceInfo.a);
                    }
                    ASSimpleFaceDetectInfo aSSimpleFaceDetectInfo = (ASSimpleFaceDetectInfo) ArraysKt___ArraysKt.firstOrNull(aSSimpleFaceDetectInfoArr);
                    if (aSSimpleFaceDetectInfo != null) {
                        XmojiRecordRootUIComponent xmojiRecordRootUIComponent = this.LIZ;
                        float score = aSSimpleFaceDetectInfo.getScore();
                        float fFloatValue = aSSimpleFaceDetectInfo.getRect().left * ((Number) xmojiRecordRootUIComponent.h.getValue()).floatValue();
                        float fFloatValue2 = aSSimpleFaceDetectInfo.getRect().right * ((Number) xmojiRecordRootUIComponent.h.getValue()).floatValue();
                        float fFloatValue3 = aSSimpleFaceDetectInfo.getRect().top * ((Number) xmojiRecordRootUIComponent.i.getValue()).floatValue();
                        float fFloatValue4 = aSSimpleFaceDetectInfo.getRect().bottom * ((Number) xmojiRecordRootUIComponent.i.getValue()).floatValue();
                        Function0 function0 = (Function0) ((C689040Qtf) xmojiRecordRootUIComponent.e.getValue()).getValue();
                        if (function0 != null && (rectF = (RectF) function0.invoke()) != null) {
                            if (fFloatValue2 > rectF.left) {
                                float f = rectF.right;
                                if (fFloatValue < f && fFloatValue3 < rectF.bottom && fFloatValue4 > rectF.top) {
                                    float fMin = (Math.min(fFloatValue2, f) - Math.max(fFloatValue, rectF.left)) / (fFloatValue2 - fFloatValue);
                                    float fMin2 = Math.min(fFloatValue4, rectF.bottom) - Math.max(fFloatValue3, rectF.top);
                                    float f2 = fFloatValue4 - fFloatValue3;
                                    float f3 = fMin2 / f2;
                                    float f4 = fMin * f3;
                                    if (f4 < 0.85d) {
                                        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("NotAllIn ");
                                        sb.append(fMin);
                                        sb.append("  ");
                                        sb.append(f3);
                                        sb.append(' ');
                                        sb.append(f4);
                                        C1G59.LIZLLL(c1339120kqJ, "XmojiRecordRootUICompon", StringBuilderCache.release(sb));
                                        xmojiRecordRootUIComponent.s0().LJ(C0RKW.LIZ);
                                        return;
                                    }
                                    if (f2 * 2 < rectF.bottom - rectF.top) {
                                        xmojiRecordRootUIComponent.s0().LJ(C0RKZ.LIZ);
                                        return;
                                    }
                                    if (score < 0.95d) {
                                        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("Unqualified score ");
                                        sb2.append(score);
                                        C1G59.LIZLLL(c1339120kqJ2, "XmojiRecordRootUICompon", StringBuilderCache.release(sb2));
                                        xmojiRecordRootUIComponent.s0().LJ(C698170RKa.LIZ);
                                        return;
                                    }
                                    xmojiRecordRootUIComponent.s0().LJ(C0RKY.LIZ);
                                    return;
                                }
                            }
                            C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("NotDetected left ");
                            sb3.append(fFloatValue);
                            sb3.append(" rectF.left ");
                            sb3.append(rectF.left);
                            sb3.append("  top ");
                            sb3.append(fFloatValue3);
                            sb3.append(" rectF.left ");
                            sb3.append(rectF.top);
                            sb3.append("  right ");
                            sb3.append(fFloatValue2);
                            sb3.append(" rectF.right ");
                            sb3.append(rectF.right);
                            sb3.append("  bottom ");
                            sb3.append(fFloatValue4);
                            sb3.append(" rectF.bottom ");
                            sb3.append(rectF.bottom);
                            C1G59.LIZLLL(c1339120kqJ3, "XmojiRecordRootUICompon", StringBuilderCache.release(sb3));
                            xmojiRecordRootUIComponent.s0().LJ(C0RKX.LIZ);
                            return;
                        }
                        C1G59.LIZLLL(C1339120kqJ.LIZIZ, "XmojiRecordRootUICompon", "value is null");
                        return;
                    }
                    return;
                }
                this.LIZ.s0().LJ(C0RKX.LIZ);
            }
        };
    }

    @Override // X.InterfaceC694420R5p
    public final void h31(int i, int i2, String imgPath) {
        String str;
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        if (!new File(imgPath).exists()) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("goGeneratePage bug img not exist, path=");
            sb.append(imgPath);
            C1G59.LIZLLL(c1339120kqJ, "XmojiRecordRootUICompon", StringBuilderCache.release(sb));
            return;
        }
        AIEmojiRouteParam aIEmojiRouteParam = this.b;
        if (aIEmojiRouteParam != null) {
            aIEmojiRouteParam.setShootCount(aIEmojiRouteParam.getShootCount() + 1);
            AIEmojiRouteParam aiEmojiRouteParam = this.b;
            Intrinsics.checkNotNullParameter(aiEmojiRouteParam, "aiEmojiRouteParam");
            String enterMethod = aiEmojiRouteParam.getEnterMethod();
            String enterFrom = aiEmojiRouteParam.getEnterFrom();
            String displayName = aiEmojiRouteParam.getDisplayName();
            if (aiEmojiRouteParam.getShootCount() > 0) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            C0RKP.LIZ("ai_emoji_record", enterMethod, displayName, enterFrom, str, 96);
            this.b.setPhotoPath(imgPath);
            IImEmojiService emojiService = IMProxy.get().getEmojiService();
            AppCompatActivity activity = getActivity();
            Bundle bundle = new Bundle();
            bundle.putAll(getActivity().getIntent().getExtras());
            bundle.putString("ai_emoji_photo_path", imgPath);
            bundle.putInt("xmoji_photo_width", i);
            bundle.putInt("xmoji_photo_height", i2);
            emojiService.openAIEmojiComposePage(activity, bundle);
            getActivity().overridePendingTransition(0, 0);
            return;
        }
        Object objLJII = getDiContainer().LJII(null, C0RKQ.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        C0RKQ c0rkq = (C0RKQ) objLJII;
        IXEmojiService iXEmojiService = (IXEmojiService) ServiceManager.get().getService(IXEmojiService.class);
        AppCompatActivity activity2 = getActivity();
        Bundle bundle2 = new Bundle();
        bundle2.putAll(getActivity().getIntent().getExtras());
        bundle2.putString("xmoji_photo_path", imgPath);
        bundle2.putInt("xmoji_photo_width", i);
        bundle2.putInt("xmoji_photo_height", i2);
        bundle2.putInt("xmoji_surface_width", c0rkq.LIZIZ);
        bundle2.putInt("xmoji_surface_height", c0rkq.LIZJ);
        bundle2.putInt("xmoji_surface_top_margin", c0rkq.LIZLLL);
        bundle2.putInt("xmoji_surface_left_margin", c0rkq.LJ);
        iXEmojiService.openXmojiComposePage(activity2, bundle2);
        getActivity().overridePendingTransition(0, 0);
        getActivity().finish();
    }
}
