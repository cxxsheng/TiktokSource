package com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.service;

import X.C0FUU;
import X.C395010FUa;
import X.InterfaceC395120FUl;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Handler;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribePanelService;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeChannel;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribePop;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribePopType;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ab.CommonSubscribeDemotionConfig;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.CommonSubscribeApi;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.bean.SubscribePopResponse;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.CommonSubscribeManager;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTask;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTaskManager;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.trigger.CommonSubscribePanelPopViewTrigger;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.panel.CommonSubscribePanel;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.panel.landscape.CommonSubscribeLandscapePanel;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CommonSubscribePanelServiceImpl implements ICommonSubscribePanelService {
    public static volatile CommonSubscribePanelServiceImpl LIZ;

    public static CommonSubscribePanelServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (CommonSubscribePanelServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CommonSubscribePanelServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribePanelService
    public final void LIZIZ(final C0FUU panelConfig) {
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        CommonSubscribePanelTask commonSubscribePanelTask = CommonSubscribePanelTaskManager.LIZ;
        if (panelConfig.LJFF == null) {
            panelConfig.LJFF = Long.valueOf(SystemClock.elapsedRealtime());
        }
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0FUf
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v30, types: [X.0FUR] */
            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                Integer numValueOf;
                FragmentActivity fragmentActivity;
                FragmentActivity fragmentActivity2;
                Application application;
                FragmentActivity fragmentActivity3;
                String str;
                int i = 1;
                CommonSubscribeManager.ServiceEnableReason reason = CommonSubscribeManager.LIZIZ(true);
                Intrinsics.checkNotNullParameter(reason, "reason");
                if (reason == CommonSubscribeManager.ServiceEnableReason.ENABLE) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    panelConfig.LIZ(-1, "无调用权限");
                    CommonSubscribePanelTask commonSubscribePanelTask2 = CommonSubscribePanelTaskManager.LIZ;
                    int i2 = C0FA1.LIZ[reason.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            i = 4;
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    i = 99;
                                } else {
                                    i = 5;
                                }
                            }
                        } else {
                            i = 3;
                        }
                    }
                    CommonSubscribePanelTaskManager.LIZIZ(i, reason.getMsg(), panelConfig);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startTask failure: from popId: ");
                    sb.append(panelConfig.LIZ);
                    sb.append(", code: -1, msg: 无调用权限");
                    C0FV4.LIZIZ("CommonSubscribePanelTaskManager", StringBuilderCache.release(sb));
                    return;
                }
                CommonSubscribePanelTask commonSubscribePanelTask3 = CommonSubscribePanelTaskManager.LIZ;
                if (commonSubscribePanelTask3 == null || commonSubscribePanelTask3.LIZIZ()) {
                    i = 0;
                }
                Integer numValueOf2 = null;
                if (i != 0) {
                    panelConfig.LIZ(-2000, "已有面板请求任务进行中");
                    CommonSubscribePanelTaskManager.LIZIZ(6, "存在进行中的面板任务", panelConfig);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("startTask failure: from popId: ");
                    sb2.append(panelConfig.LIZ);
                    sb2.append(", running popId: ");
                    CommonSubscribePanelTask commonSubscribePanelTask4 = CommonSubscribePanelTaskManager.LIZ;
                    if (commonSubscribePanelTask4 != null) {
                        str = commonSubscribePanelTask4.LIZ;
                    } else {
                        str = null;
                    }
                    sb2.append(str);
                    sb2.append(", task: ");
                    CommonSubscribePanelTask commonSubscribePanelTask5 = CommonSubscribePanelTaskManager.LIZ;
                    if (commonSubscribePanelTask5 != null) {
                        numValueOf2 = Integer.valueOf(commonSubscribePanelTask5.hashCode());
                    }
                    sb2.append(numValueOf2);
                    sb2.append(", code: -2000, msg: 已有面板请求任务进行中");
                    C0FV4.LIZIZ("CommonSubscribePanelTaskManager", StringBuilderCache.release(sb2));
                    return;
                }
                Activity topActivity = ActivityStack.getTopActivity();
                if ((topActivity instanceof FragmentActivity) && (fragmentActivity3 = (FragmentActivity) topActivity) != null) {
                    ((C2309421FLd) CommonSubscribePanelTaskManager.LIZJ.getValue()).LIZIZ(fragmentActivity3, AFLambdaS360S0000000_8.get$arr$(196));
                }
                if (((C0EQU) CommonSubscribeDemotionConfig.LIZIZ.getValue()).LIZJ() > 0) {
                    ((Handler) CommonSubscribePanelTaskManager.LIZLLL.getValue()).postDelayed(CommonSubscribePanelTaskManager.LJ, r0 * 1000);
                }
                C0FUU c0fuu = panelConfig;
                CommonSubscribePanelTaskManager.LIZ = new CommonSubscribePanelTask(c0fuu.LIZ, c0fuu);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("startTask success: popId: ");
                sb3.append(panelConfig.LIZ);
                sb3.append(", task: ");
                CommonSubscribePanelTask commonSubscribePanelTask6 = CommonSubscribePanelTaskManager.LIZ;
                if (commonSubscribePanelTask6 != null) {
                    numValueOf = Integer.valueOf(commonSubscribePanelTask6.hashCode());
                } else {
                    numValueOf = null;
                }
                sb3.append(numValueOf);
                sb3.append(", ");
                sb3.append(panelConfig);
                C0FV4.LIZIZ("CommonSubscribePanelTaskManager", StringBuilderCache.release(sb3));
                final CommonSubscribePanelTask commonSubscribePanelTask7 = CommonSubscribePanelTaskManager.LIZ;
                if (commonSubscribePanelTask7 != null) {
                    if (commonSubscribePanelTask7.LIZIZ()) {
                        CommonSubscribePanelTask.LIZLLL(-1, 99, "isCanceled when task run", commonSubscribePanelTask7.LIZIZ);
                        return;
                    }
                    commonSubscribePanelTask7.LIZJ = CommonSubscribePanelTask.Status.RUNNING;
                    Activity topActivity2 = ActivityStack.getTopActivity();
                    if (!(topActivity2 instanceof FragmentActivity)) {
                        topActivity2 = null;
                    }
                    WeakReference<FragmentActivity> weakReference = new WeakReference<>(topActivity2);
                    commonSubscribePanelTask7.LJI = weakReference;
                    if (weakReference.get() == null) {
                        commonSubscribePanelTask7.LIZ(0, "activity 为空");
                        CommonSubscribePanelTask.LIZLLL(-1, 99, "recordRunningActivity null", commonSubscribePanelTask7.LIZIZ);
                        return;
                    }
                    Context contextLIZJ = C840820Wrt.LIZJ();
                    if ((contextLIZJ instanceof Application) && (application = (Application) contextLIZJ) != null) {
                        application.registerActivityLifecycleCallbacks((C395190FUs) commonSubscribePanelTask7.LJIIIIZZ.getValue());
                    }
                    WeakReference<FragmentActivity> weakReference2 = commonSubscribePanelTask7.LJI;
                    if (weakReference2 != null && (fragmentActivity2 = weakReference2.get()) != null) {
                        PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, fragmentActivity2, fragmentActivity2), CommonSubscribePanelPopViewTrigger.LIZ);
                    }
                    WeakReference<FragmentActivity> weakReference3 = commonSubscribePanelTask7.LJI;
                    if (weakReference3 != null && (fragmentActivity = weakReference3.get()) != null) {
                        commonSubscribePanelTask7.LIZLLL = DuxToastV2.LJ(DuxToastV2.INSTANCE, fragmentActivity, null, true, true, null, 50);
                    }
                    CommonSubscribePanelTask.LIZLLL(0, 0, null, commonSubscribePanelTask7.LIZIZ);
                    Lazy lazy = CommonSubscribeApi.LIZ;
                    commonSubscribePanelTask7.LJFF = CommonSubscribeApi.LIZLLL(commonSubscribePanelTask7.LIZ, new InterfaceC390170FBk<SubscribePopResponse>() { // from class: X.0FUR
                        @Override // X.InterfaceC390170FBk
                        public final void onFailure(Throwable th) {
                            commonSubscribePanelTask7.LJFF(-2001, "网络请求失败");
                        }

                        @Override // X.InterfaceC390170FBk
                        public final void onSuccess(SubscribePopResponse subscribePopResponse) {
                            SubscribePop subscribePopLJJLIIIJLJLI;
                            SubscribePop subscribePopLJJLIIIJLJLI2;
                            Integer numValueOf3;
                            C0FUX commonSubscribePanel;
                            FragmentActivity fragmentActivity4;
                            WeakReference<FragmentActivity> weakReference4;
                            FragmentActivity fragmentActivity5;
                            Resources resources;
                            Configuration configuration;
                            SubscribePop subscribePopLJJLIIIJLJLI3;
                            List<Subcategory> subcategoryList;
                            SubscribePopResponse subscribePopResponse2 = subscribePopResponse;
                            boolean z2 = true;
                            if (subscribePopResponse2 != null && subscribePopResponse2.status_code == 0) {
                                commonSubscribePanelTask7.getClass();
                                FragmentManager supportFragmentManager = null;
                                if (subscribePopResponse2 != null && (subscribePopLJJLIIIJLJLI = subscribePopResponse2.LJJLIIIJLJLI()) != null) {
                                    int popType = subscribePopLJJLIIIJLJLI.getPopType();
                                    if (popType == SubscribePopType.NOTICE_POP.getValue()) {
                                        ServiceAccount serviceAccount = subscribePopLJJLIIIJLJLI.getServiceAccount();
                                        if (serviceAccount != null && (subcategoryList = serviceAccount.getSubcategoryList()) != null && !subcategoryList.isEmpty()) {
                                            if (!(subcategoryList instanceof Collection) || !subcategoryList.isEmpty()) {
                                                Iterator<T> it = subcategoryList.iterator();
                                                while (it.hasNext()) {
                                                    List<SubscribeChannel> channelList = ((Subcategory) it.next()).getChannelList();
                                                    if (channelList == null || channelList.size() != 1) {
                                                    }
                                                }
                                            }
                                            CommonSubscribePanelTask commonSubscribePanelTask8 = commonSubscribePanelTask7;
                                            if (!commonSubscribePanelTask8.LIZIZ()) {
                                                PopupToast popupToast = commonSubscribePanelTask8.LIZLLL;
                                                if (popupToast != null) {
                                                    popupToast.dismiss();
                                                }
                                                commonSubscribePanelTask8.LIZLLL = null;
                                                C0FUV c0fuv = new C0FUV();
                                                if (subscribePopResponse2 != null) {
                                                    subscribePopLJJLIIIJLJLI2 = subscribePopResponse2.LJJLIIIJLJLI();
                                                } else {
                                                    subscribePopLJJLIIIJLJLI2 = null;
                                                }
                                                c0fuv.LIZ = subscribePopLJJLIIIJLJLI2;
                                                c0fuv.LIZJ = commonSubscribePanelTask8;
                                                String str2 = commonSubscribePanelTask8.LIZIZ.LIZIZ;
                                                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                                                c0fuv.LJ = str2;
                                                if (subscribePopResponse2 != null && (subscribePopLJJLIIIJLJLI3 = subscribePopResponse2.LJJLIIIJLJLI()) != null) {
                                                    numValueOf3 = Integer.valueOf(subscribePopLJJLIIIJLJLI3.getPopType());
                                                } else {
                                                    numValueOf3 = null;
                                                }
                                                int value = SubscribePopType.ONLY_CARD_POP.getValue();
                                                if (numValueOf3 == null || numValueOf3.intValue() != value || (weakReference4 = commonSubscribePanelTask8.LJI) == null || (fragmentActivity5 = weakReference4.get()) == null || (resources = fragmentActivity5.getResources()) == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 2 || IPadCommonServiceDelegate.INSTANCE.isPad()) {
                                                    z2 = false;
                                                }
                                                c0fuv.LJI = z2;
                                                if (z2) {
                                                    commonSubscribePanel = new CommonSubscribeLandscapePanel();
                                                } else {
                                                    commonSubscribePanel = new CommonSubscribePanel();
                                                }
                                                commonSubscribePanel.init(c0fuv);
                                                commonSubscribePanelTask8.LJ(new ALambdaS892S0100000_8(commonSubscribePanel, 155));
                                                WeakReference<FragmentActivity> weakReference5 = commonSubscribePanelTask8.LJI;
                                                if (weakReference5 != null && (fragmentActivity4 = weakReference5.get()) != null) {
                                                    supportFragmentManager = fragmentActivity4.getSupportFragmentManager();
                                                }
                                                String strShowPanel = commonSubscribePanel.showPanel(supportFragmentManager, "");
                                                if (strShowPanel != null) {
                                                    commonSubscribePanelTask8.LIZ(0, strShowPanel);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    } else if (popType == SubscribePopType.NOTICE_X_POP.getValue()) {
                                    }
                                }
                                commonSubscribePanelTask7.LJFF(-2002, "面板数据不合法");
                                return;
                            }
                            commonSubscribePanelTask7.LJFF(-2001, "status_code != 0");
                        }
                    });
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.api.commonsubscribe.ICommonSubscribePanelService
    public final void LIZ(String popId, InterfaceC395120FUl interfaceC395120FUl) {
        Intrinsics.checkNotNullParameter(popId, "popId");
        CommonSubscribePanelTask commonSubscribePanelTask = CommonSubscribePanelTaskManager.LIZ;
        CommonSubscribePanelTaskManager.LIZ(popId, new C395010FUa(-2006, "业务调用 cancel", null, false, interfaceC395120FUl, 12));
    }
}
