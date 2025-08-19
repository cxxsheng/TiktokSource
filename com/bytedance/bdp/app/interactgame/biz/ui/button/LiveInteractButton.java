package com.bytedance.bdp.app.interactgame.biz.ui.button;

import X.AbstractC1796310wji;
import X.C1796300wjh;
import X.C1796320wjj;
import X.C1796390wjq;
import Y.ACListenerS48S0100000_11;
import android.app.Application;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class LiveInteractButton extends AbstractC1796310wji {
    public static int LJIIIIZZ = 1;
    public final InteractGameContext LIZ;
    public final Application LIZIZ;
    public final C1796300wjh LIZJ;
    public final int LIZLLL;
    public FrameLayout LJ;
    public final TextView LJFF;
    public final RoundedImageView LJI;
    public final FrameLayout LJII;

    public enum TYPE {
        UNKNOWN(-1),
        TEXT(0),
        IMAGE(1);

        public final int value;

        public final int getValue() {
            return this.value;
        }

        TYPE(int i) {
            this.value = i;
        }
    }

    @Override // X.AbstractC1796310wji
    public final int LIZ() {
        return this.LIZLLL;
    }

    public final void LJ() {
        BdpLogger.i("LiveInteractButton", "apply button style");
        if (this.LJII.getParent() == null) {
            FrameLayout frameLayout = this.LJ;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parentView");
                frameLayout = null;
            }
            FrameLayout frameLayout2 = this.LJII;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.LIZJ.LJIIIZ(), this.LIZJ.LJ());
            layoutParams.leftMargin = this.LIZJ.LJI();
            layoutParams.topMargin = this.LIZJ.LJIIIIZZ();
            frameLayout.addView(frameLayout2, layoutParams);
        } else {
            FrameLayout frameLayout3 = this.LJII;
            ViewGroup.LayoutParams layoutParams2 = frameLayout3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
            layoutParams3.width = this.LIZJ.LJIIIZ();
            layoutParams3.height = this.LIZJ.LJ();
            layoutParams3.leftMargin = this.LIZJ.LJI();
            layoutParams3.topMargin = this.LIZJ.LJIIIIZZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams3);
        }
        this.LJI.setBorderColor(UIUtils.parseColor(this.LIZJ.LIZIZ.optString("borderColor", "#FFFFFF"), "#FFFFFF"));
        this.LJI.setBorderWidth(this.LIZJ.LIZIZ());
        this.LJI.setCornerRadius(this.LIZJ.LIZ());
        if (this.LIZJ.LJIIJ() != TYPE.IMAGE) {
            this.LJI.setImageDrawable(new ColorDrawable(UIUtils.parseColor(this.LIZJ.LIZIZ.optString("backgroundColor", "#FFFFFF"), "#FFFFFF")));
        } else {
            this.LJI.invalidate();
        }
        int i = C1796320wjj.LIZ[this.LIZJ.LJIIJ().ordinal()];
        if (i != 1) {
            if (i == 2) {
                C1796300wjh c1796300wjh = this.LIZJ;
                if (c1796300wjh.LIZJ) {
                    c1796300wjh.LIZJ = false;
                    String strLJFF = c1796300wjh.LJFF();
                    Chain<Object> chainCreate = Chain.Companion.create();
                    chainCreate.runOnIO();
                    Chain<N> map = chainCreate.map(new ALambdaS230S1100000_11(this, strLJFF, 1));
                    map.runOnMain();
                    Chain map2 = map.map(new ALambdaS972S0100000_35(this, 4));
                    final LiveInteractButton$applyStyle$5 liveInteractButton$applyStyle$5 = (LiveInteractButton$applyStyle$5) new Function2<Flow, Throwable, Unit>() { // from class: com.bytedance.bdp.app.interactgame.biz.ui.button.LiveInteractButton$applyStyle$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th) {
                            Throwable e = th;
                            Intrinsics.checkNotNullParameter(flow, "$this$catch");
                            Intrinsics.checkNotNullParameter(e, "e");
                            BdpLogger.e("LiveInteractButton", "load error, message=", e.getMessage());
                            return Unit.INSTANCE;
                        }
                    };
                    map2.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hnu
                        @Override // com.bytedance.bdp.appbase.chain.ICnCall
                        public final Object call(Object param, Flow flow) {
                            Function2 function2 = liveInteractButton$applyStyle$5;
                            Intrinsics.checkNotNullExpressionValue(flow, "flow");
                            Intrinsics.checkNotNullExpressionValue(param, "param");
                            return function2.invoke(flow, param);
                        }
                    }).start();
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = this.LJFF;
        String strOptString = this.LIZJ.LIZIZ.optString("text", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(TEXT, \"\")");
        textView.setText(strOptString);
        int iLIZIZ = (int) this.LIZJ.LIZIZ();
        this.LJFF.setPadding(iLIZIZ, iLIZIZ, iLIZIZ, iLIZIZ);
        this.LJFF.setTextSize(this.LIZJ.LIZIZ.optInt("fontSize", 16));
        this.LJFF.setGravity(this.LIZJ.LJII() | 16);
        this.LJFF.setTextColor(UIUtils.parseColor(this.LIZJ.LIZIZ.optString("textColor", "#000000"), "#000000"));
        if (Build.VERSION.SDK_INT < 28) {
            return;
        }
        this.LJFF.setLineHeight(this.LIZJ.LIZIZ.optInt("lineHeight", 40));
    }

    @Override // X.AbstractC1796310wji
    public final ExtendDataFetchResult<SandboxJsonObject, NativeViewManager.NativeViewError> LIZIZ(FrameLayout parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        BdpLogger.i("LiveInteractButton", "init interact button");
        this.LJ = parentView;
        LJ();
        ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
        C1796390wjq c1796390wjq = new C1796390wjq();
        c1796390wjq.LIZ.put("buttonId", String.valueOf(this.LIZLLL));
        SandboxJsonObject sandboxJsonObject = c1796390wjq.LIZ;
        Intrinsics.checkNotNullExpressionValue(sandboxJsonObject, "create().buttonId(getViewId().toString()).build()");
        return companion.createOK(sandboxJsonObject);
    }

    @Override // X.AbstractC1796310wji
    public final void LIZJ(ExtendDataFetchListener<SandboxJsonObject, NativeViewManager.NativeViewError> extendDataFetchListener) {
        BdpLogger.i("LiveInteractButton", "destroy interact button");
        FrameLayout frameLayout = this.LJ;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentView");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, this.LJII);
        if (extendDataFetchListener != null) {
            extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createOK(new SandboxJsonObject()));
        }
    }

    public LiveInteractButton(InteractGameContext appContext, JSONObject styleJSONObject) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(styleJSONObject, "styleJSONObject");
        this.LIZ = appContext;
        Application applicationContext = appContext.getApplicationContext();
        this.LIZIZ = applicationContext;
        this.LIZJ = new C1796300wjh(applicationContext, styleJSONObject);
        int i = LJIIIIZZ;
        LJIIIIZZ = i + 1;
        this.LIZLLL = i;
        TextView textView = new TextView(applicationContext);
        this.LJFF = textView;
        RoundedImageView roundedImageView = new RoundedImageView(applicationContext);
        this.LJI = roundedImageView;
        FrameLayout frameLayout = new FrameLayout(applicationContext);
        frameLayout.addView(roundedImageView);
        frameLayout.addView(textView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS48S0100000_11(this, 0));
        this.LJII = frameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4 A[Catch: Exception -> 0x0115, TryCatch #0 {Exception -> 0x0115, blocks: (B:23:0x008b, B:25:0x0093, B:27:0x009b, B:30:0x00a4, B:32:0x00ac, B:34:0x00b4, B:36:0x00bd, B:38:0x00c7, B:39:0x00c9, B:41:0x00cf, B:43:0x00e6, B:44:0x00e8), top: B:53:0x008b }] */
    @Override // X.AbstractC1796310wji
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(org.json.JSONObject r9, java.lang.String r10, com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.interactgame.biz.ui.button.LiveInteractButton.LIZLLL(org.json.JSONObject, java.lang.String, com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener):void");
    }
}
