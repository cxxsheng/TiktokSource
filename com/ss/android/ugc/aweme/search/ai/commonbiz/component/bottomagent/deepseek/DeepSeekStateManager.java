package com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek;

import X.C099T;
import X.C1200500hEj;
import X.C23612096x;
import X.C649002Yj;
import X.C649102Yk;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS63S0100000_26;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiInputHotZoneExperiment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes45.dex */
public final class DeepSeekStateManager {
    public static final Keva LJIILIIL = Keva.getRepo("search_ai_deep_seek");
    public final FragmentActivity LIZ;
    public final View LIZIZ;
    public final String LIZJ;
    public final Lazy LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Lazy LJII;
    public final View LJIIIIZZ;
    public final View LJIIIZ;
    public final SmartImageView LJIIJ;
    public final TextView LJIIJJI;
    public final View LJIIL;

    public final SearchAiViewModel LIZIZ() {
        return (SearchAiViewModel) this.LIZLLL.getValue();
    }

    public final void LIZ() {
        SearchAiViewModel searchAiViewModelLIZIZ;
        SearchAIInputEditBar searchAIInputEditBar;
        ConstraintLayout constraintLayout;
        MutableLiveData<Boolean> mutableLiveData;
        SearchAiViewModel searchAiViewModelLIZIZ2 = LIZIZ();
        if (searchAiViewModelLIZIZ2 != null && (mutableLiveData = searchAiViewModelLIZIZ2.k) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        LJ(this, this.LJFF, Boolean.FALSE, 4);
        if (SearchAiInputHotZoneExperiment.LIZ() && (searchAiViewModelLIZIZ = LIZIZ()) != null && (searchAIInputEditBar = searchAiViewModelLIZIZ.E) != null && (constraintLayout = searchAIInputEditBar.LJJI) != null) {
            constraintLayout.setBackgroundResource(R.drawable.__res_0x7f085381);
        }
    }

    public final void LIZLLL() {
        UserModelConfig userModelConfigLIZ;
        String currentModel;
        UserModelConfig userModelConfig;
        C649102Yk c649102YkLIZ = C649002Yj.LIZ();
        if (c649102YkLIZ != null && (userModelConfigLIZ = c649102YkLIZ.LIZ()) != null) {
            SearchAiViewModel searchAiViewModelLIZIZ = LIZIZ();
            if (searchAiViewModelLIZIZ != null && (userModelConfig = searchAiViewModelLIZIZ.l) != null) {
                currentModel = userModelConfig.getCurrentModel();
            } else {
                currentModel = null;
            }
            userModelConfigLIZ.setCurrentModel(currentModel);
        }
        Keva keva = C649002Yj.LIZ;
        if (keva != null) {
            keva.storeString("current_aigc_model_config", GsonProtectorUtils.toJson(C649002Yj.LIZJ, c649102YkLIZ));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            r6 = this;
            androidx.fragment.app.FragmentActivity r0 = r6.LIZ
            boolean r5 = X.C0Z8X.LIZ(r0)
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel r0 = r6.LIZIZ()
            r4 = 0
            if (r5 == 0) goto L6a
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.UserModelConfig r0 = r0.l
            if (r0 == 0) goto L75
            java.lang.String r3 = r0.getIconDark()
        L17:
            r2 = 0
            r1 = 1
            if (r3 == 0) goto L62
            int r0 = r3.length()
            if (r0 == 0) goto L62
            com.bytedance.lighten.loader.SmartImageView r0 = r6.LJIIJ
            if (r0 == 0) goto L28
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIJJI(r0, r1)
        L28:
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r3)
            java.lang.String r0 = r6.LIZJ
            r1.callerId(r0)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r1.bitmapConfig(r0)
            com.bytedance.lighten.core.ScaleType r0 = com.bytedance.lighten.core.ScaleType.CENTER_CROP
            r1.actualImageScaleType(r0)
            com.bytedance.lighten.loader.SmartImageView r0 = r6.LJIIJ
            r1.into(r0)
            X.099R r0 = new X.099R
            r0.<init>()
            r1.display(r0)
        L48:
            android.widget.TextView r1 = r6.LJIIJJI
            if (r1 == 0) goto L5d
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel r0 = r6.LIZIZ()
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.UserModelConfig r0 = r0.l
            if (r0 == 0) goto L60
            java.lang.String r0 = r0.getTitle()
        L5a:
            r1.setText(r0)
        L5d:
            if (r5 == 0) goto L77
            goto L86
        L60:
            r0 = r4
            goto L5a
        L62:
            com.bytedance.lighten.loader.SmartImageView r0 = r6.LJIIJ
            if (r0 == 0) goto L48
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIJJI(r0, r2)
            goto L48
        L6a:
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.UserModelConfig r0 = r0.l
            if (r0 == 0) goto L75
            java.lang.String r3 = r0.getIconLight()
            goto L17
        L75:
            r3 = r4
            goto L17
        L77:
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel r0 = r6.LIZIZ()     // Catch: java.lang.Exception -> Lc2
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.UserModelConfig r0 = r0.l     // Catch: java.lang.Exception -> Lc2
            if (r0 == 0) goto L94
            java.lang.String r4 = r0.getBgLight()     // Catch: java.lang.Exception -> Lc2
            goto L94
        L86:
            com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel r0 = r6.LIZIZ()     // Catch: java.lang.Exception -> Lc2
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.UserModelConfig r0 = r0.l     // Catch: java.lang.Exception -> Lc2
            if (r0 == 0) goto L94
            java.lang.String r4 = r0.getBgDark()     // Catch: java.lang.Exception -> Lc2
        L94:
            android.graphics.drawable.GradientDrawable r1 = new android.graphics.drawable.GradientDrawable     // Catch: java.lang.Exception -> Lc2
            r1.<init>()     // Catch: java.lang.Exception -> Lc2
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiInputHotZoneExperiment.LIZ()     // Catch: java.lang.Exception -> Lc2
            if (r0 == 0) goto Lb7
            r0 = 16
            float r0 = X.C938603ev.LIZ(r0)     // Catch: java.lang.Exception -> Lc2
            r1.setCornerRadius(r0)     // Catch: java.lang.Exception -> Lc2
        La8:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r4)     // Catch: java.lang.Exception -> Lc2
            r1.setColor(r0)     // Catch: java.lang.Exception -> Lc2
            android.view.View r0 = r6.LJIIL     // Catch: java.lang.Exception -> Lc2
            if (r0 == 0) goto Lce
            r0.setBackgroundDrawable(r1)     // Catch: java.lang.Exception -> Lc2
            goto Lc1
        Lb7:
            r0 = 12
            float r0 = X.C938603ev.LIZ(r0)     // Catch: java.lang.Exception -> Lc2
            r1.setCornerRadius(r0)     // Catch: java.lang.Exception -> Lc2
            goto La8
        Lc1:
            return
        Lc2:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.ai.commonbiz.com3.bottomagent.deepseek.DeepSeekStateManager"
            java.lang.String r2 = "updateModelUiConfig"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.DeepSeekStateManager.LJFF():void");
    }

    public final void LIZJ(C649102Yk c649102Yk) {
        Boolean value;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        boolean z;
        SearchAiViewModel searchAiViewModelLIZIZ;
        UserModelConfig userModelConfigLIZ = c649102Yk.LIZ();
        if (userModelConfigLIZ != null && (searchAiViewModelLIZIZ = LIZIZ()) != null) {
            searchAiViewModelLIZIZ.l = userModelConfigLIZ;
        }
        UserModelConfig userModelConfigLIZ2 = c649102Yk.LIZ();
        if (userModelConfigLIZ2 != null) {
            SearchAiViewModel searchAiViewModelLIZIZ2 = LIZIZ();
            if (searchAiViewModelLIZIZ2 != null && (mutableLiveData2 = searchAiViewModelLIZIZ2.k) != null) {
                if (Intrinsics.areEqual(userModelConfigLIZ2.getCurrentModel(), userModelConfigLIZ2.getAigcModelName()) && StringExtKt.isNotNullOrEmpty(userModelConfigLIZ2.getCurrentModel())) {
                    z = true;
                } else {
                    z = false;
                }
                mutableLiveData2.setValue(Boolean.valueOf(z));
            }
            String str = this.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshUiConfig: ");
            SearchAiViewModel searchAiViewModelLIZIZ3 = LIZIZ();
            if (searchAiViewModelLIZIZ3 != null && (mutableLiveData = searchAiViewModelLIZIZ3.k) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            sb.append(value);
            C1200500hEj.LIZIZ(str, StringBuilderCache.release(sb));
        }
        LJFF();
    }

    public DeepSeekStateManager(FragmentActivity activity, View root) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        NextLiveData<Boolean> nextLiveData;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(root, "root");
        this.LIZ = activity;
        this.LIZIZ = root;
        this.LIZJ = "DeepSeekStateManager";
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 638));
        this.LJ = "search_ai_settings";
        this.LJFF = "default";
        this.LJI = "current_model";
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(386));
        SearchAiViewModel searchAiViewModelLIZIZ = LIZIZ();
        if (searchAiViewModelLIZIZ != null && (nextLiveData = searchAiViewModelLIZIZ.s) != null) {
            nextLiveData.observe(activity, new C23612096x(new ALambdaS888S0100000_4(this, 669)));
        }
        SearchAiViewModel searchAiViewModelLIZIZ2 = LIZIZ();
        if (searchAiViewModelLIZIZ2 != null && (mutableLiveData2 = searchAiViewModelLIZIZ2.f12013m) != null) {
            mutableLiveData2.observe(activity, new C23612096x(new ALambdaS888S0100000_4(this, 670)));
        }
        SearchAiViewModel searchAiViewModelLIZIZ3 = LIZIZ();
        if (searchAiViewModelLIZIZ3 != null && (mutableLiveData = searchAiViewModelLIZIZ3.k) != null) {
            mutableLiveData.observe(activity, new C23612096x(new ALambdaS910S0100000_26(this, 246)));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.ftk);
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS42S0100000_4(this, 493));
        }
        this.LJIIJ = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.w1y);
        this.LJIIJJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.ftl);
        this.LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.lwx);
        this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.lwy);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.ftj)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS63S0100000_26(this, 34));
        }
        if (!C099T.LIZ()) {
            C649102Yk c649102YkLIZ = C649002Yj.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" last model=");
            sb.append(c649102YkLIZ);
            C1200500hEj.LJII("DeepSeekStateManager", StringBuilderCache.release(sb));
            if (c649102YkLIZ != null) {
                LIZJ(c649102YkLIZ);
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new DeepSeekStateManager$getCurrentModelConfig$2(this, null), 2, null);
        }
    }

    public static void LJ(DeepSeekStateManager deepSeekStateManager, String str, Boolean bool, int i) {
        Boolean bool2 = bool;
        String str2 = str;
        if ((i & 1) != 0) {
            str2 = deepSeekStateManager.LJFF;
        }
        if ((i & 2) != 0) {
            bool2 = null;
        }
        deepSeekStateManager.getClass();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new DeepSeekStateManager$updateModelState$1(deepSeekStateManager, str2, bool2, null, null), 2, null);
    }
}
