package com.ss.android.ugc.aweme.face2face.game;

import X.C536050KtU;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.face2face.game.EffectGameFragment;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.effect.BefViewParams;
import com.ss.android.ugc.aweme.services.effect.IBefViewMessageListener;
import com.ss.android.ugc.aweme.services.effect.IEffectSdkService;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class EffectGameFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int g = 0;
    public View d;
    public boolean e;
    public Map<Integer, View> c = new LinkedHashMap();
    public final C536050KtU f = new IBefViewMessageListener() { // from class: X.0KtU
        @Override // com.ss.android.ugc.aweme.services.effect.IBefViewMessageListener
        public final void onMessageReceived(long j, long j2, final long j3, final String str) {
            if (j == 20737 && j2 != 1) {
                if (j2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        final EffectGameFragment effectGameFragment = this.LIZ;
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0KuC
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                SmartRouter.buildRoute(effectGameFragment.getContext(), str).open();
                            }
                        });
                        return;
                    }
                    return;
                }
                if (j2 != 4) {
                    return;
                }
                final EffectGameFragment effectGameFragment2 = this.LIZ;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0KtV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        long j4 = j3;
                        if (j4 == 0) {
                            EffectGameFragment effectGameFragment3 = effectGameFragment2;
                            View view_$_findCachedViewById = effectGameFragment3._$_findCachedViewById(R.id.close);
                            if (view_$_findCachedViewById != null) {
                                view_$_findCachedViewById.setAlpha(1.0f);
                            }
                            View view_$_findCachedViewById2 = effectGameFragment3._$_findCachedViewById(R.id.close);
                            if (view_$_findCachedViewById2 != null) {
                                view_$_findCachedViewById2.setClickable(true);
                            }
                            if (effectGameFragment3.e) {
                                View view_$_findCachedViewById3 = effectGameFragment3._$_findCachedViewById(R.id.xzn);
                                if (view_$_findCachedViewById3 != null) {
                                    view_$_findCachedViewById3.setAlpha(1.0f);
                                }
                                View view_$_findCachedViewById4 = effectGameFragment3._$_findCachedViewById(R.id.xzn);
                                if (view_$_findCachedViewById4 != null) {
                                    view_$_findCachedViewById4.setClickable(true);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (j4 != 1) {
                            return;
                        }
                        EffectGameFragment effectGameFragment4 = effectGameFragment2;
                        View view_$_findCachedViewById5 = effectGameFragment4._$_findCachedViewById(R.id.close);
                        if (view_$_findCachedViewById5 != null) {
                            view_$_findCachedViewById5.setAlpha(0.5f);
                        }
                        View view_$_findCachedViewById6 = effectGameFragment4._$_findCachedViewById(R.id.close);
                        if (view_$_findCachedViewById6 != null) {
                            view_$_findCachedViewById6.setClickable(false);
                        }
                        if (!effectGameFragment4.e) {
                            return;
                        }
                        View view_$_findCachedViewById7 = effectGameFragment4._$_findCachedViewById(R.id.xzn);
                        if (view_$_findCachedViewById7 != null) {
                            view_$_findCachedViewById7.setAlpha(0.5f);
                        }
                        View view_$_findCachedViewById8 = effectGameFragment4._$_findCachedViewById(R.id.xzn);
                        if (view_$_findCachedViewById8 == null) {
                            return;
                        }
                        view_$_findCachedViewById8.setClickable(false);
                    }
                });
            }
        }
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/face2face/game/EffectGameFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EffectGameFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Effect effect;
        String unzipPath;
        IEffectSdkService iEffectSdkServiceEffectSdkService;
        List<String> tags;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        View viewCreateBefView = null;
        if (arguments != null) {
            effect = (Effect) arguments.getParcelable("effect_key");
            if (effect != null && (tags = effect.getTags()) != null && tags.contains("settingBtn")) {
                this.e = true;
                ImageView imageView = (ImageView) _$_findCachedViewById(R.id.xzn);
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.xzn);
                if (view_$_findCachedViewById != null) {
                    ViewExtensionFunctionsKt.onDebounceClick(500L, view_$_findCachedViewById, new ALambdaS896S0100000_12(this, 310));
                }
            }
        } else {
            effect = null;
        }
        Context context = getContext();
        if (context != null) {
            if (effect == null || (unzipPath = effect.getUnzipPath()) == null) {
                unzipPath = "";
            }
            BefViewParams befViewParams = new BefViewParams(this, context, unzipPath, new ViewGroup.LayoutParams(-1, -1), this.f, 60.0d, -1, -1, false);
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
            if (iExternalService != null && (iEffectSdkServiceEffectSdkService = iExternalService.effectSdkService()) != null) {
                viewCreateBefView = iEffectSdkServiceEffectSdkService.createBefView(befViewParams);
            }
            this.d = viewCreateBefView;
            ((ViewGroup) _$_findCachedViewById(R.id.container)).addView(this.d);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.close);
        if (view_$_findCachedViewById2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view_$_findCachedViewById2, new ALambdaS896S0100000_12(this, 311));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12f7, viewGroup, false);
    }
}
