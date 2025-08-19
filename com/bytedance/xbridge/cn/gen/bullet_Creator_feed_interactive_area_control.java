package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class bullet_Creator_feed_interactive_area_control {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0qp2
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "feed_interactive_area_control";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                int i;
                Fragment fragmentLIZLLL;
                C1673830tYA<Integer> c1673830tYA;
                Fragment fragmentLIZLLL2;
                C1673830tYA<Integer> c1673830tYA2;
                Fragment fragmentLIZLLL3;
                C1673830tYA<Integer> c1673830tYA3;
                final Fragment fragmentLIZLLL4;
                AwemeRawAd awemeRawAdLIZIZ;
                C1673830tYA<Boolean> c1673830tYA4;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                C1569040qp9 c1569040qp9 = (C1569040qp9) getContextProviderFactory().provideInstance(C1569040qp9.class);
                try {
                    int iOptInt = params.optInt("type");
                    final boolean zOptBoolean = params.optBoolean("hidden");
                    if (!zOptBoolean) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    if (iOptInt != 1) {
                        if (iOptInt != 2) {
                            if (iOptInt != 3) {
                                if (iOptInt == 4 && c1569040qp9 != null && (fragmentLIZLLL4 = c1569040qp9.LIZLLL()) != null) {
                                    C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(fragmentLIZLLL4, 6);
                                    if (c1673740tY1LIZ != null && (c1673830tYA4 = c1673740tY1LIZ.d) != null && Intrinsics.areEqual(c1673830tYA4.getValue(), Boolean.TRUE)) {
                                        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0qux
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                C1673830tYA<C21401418iP> c1673830tYA5;
                                                AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(fragmentLIZLLL4);
                                                if (adFeedUIControlVMLIZ != null && (c1673830tYA5 = adFeedUIControlVMLIZ.e) != null) {
                                                    c1673830tYA5.setValue(new C21401418iP(zOptBoolean, "loki_jsb", false));
                                                }
                                            }
                                        });
                                    } else {
                                        SplashAdLogger.COMMON.i("InteractiveAreaControl", "ViewHolder is not selected");
                                    }
                                    if (zOptBoolean && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(c1569040qp9.LIZIZ())) != null && awemeRawAdLIZIZ.isSimilarAdShowing()) {
                                        ((C13HO) ViewModelProviders.of(fragmentLIZLLL4).get(C13HO.class)).b.postValue(Unit.INSTANCE);
                                    }
                                    iReturn.onSuccess(null);
                                    return;
                                }
                            } else if (c1569040qp9 != null && (fragmentLIZLLL3 = c1569040qp9.LIZLLL()) != null) {
                                AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(fragmentLIZLLL3);
                                if (adFeedUIControlVMLIZ != null && (c1673830tYA3 = adFeedUIControlVMLIZ.c) != null) {
                                    c1673830tYA3.postValue(Integer.valueOf(i));
                                }
                                iReturn.onSuccess(null);
                                return;
                            }
                        } else if (c1569040qp9 != null && (fragmentLIZLLL2 = c1569040qp9.LIZLLL()) != null) {
                            AdFeedUIControlVM adFeedUIControlVMLIZ2 = AdFeedUIControlVM.Companion.LIZ(fragmentLIZLLL2);
                            if (adFeedUIControlVMLIZ2 != null && (c1673830tYA2 = adFeedUIControlVMLIZ2.b) != null) {
                                c1673830tYA2.postValue(Integer.valueOf(i));
                            }
                            iReturn.onSuccess(null);
                            return;
                        }
                    } else if (c1569040qp9 != null && (fragmentLIZLLL = c1569040qp9.LIZLLL()) != null) {
                        AdFeedUIControlVM adFeedUIControlVMLIZ3 = AdFeedUIControlVM.Companion.LIZ(fragmentLIZLLL);
                        if (adFeedUIControlVMLIZ3 != null && (c1673830tYA = adFeedUIControlVMLIZ3.a) != null) {
                            c1673830tYA.postValue(Integer.valueOf(i));
                        }
                        iReturn.onSuccess(null);
                        return;
                    }
                    iReturn.onFailed(0, "context data is null");
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.xbr2.xbr3.int135", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
    }
}
