package com.bytedance.xbridge.cn.gen;

import X.AbstractC1498350oz8;
import android.app.Activity;
import android.view.Window;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.base.container.IPopupContainer;
import com.bytedance.android.anniex.lite.container.AnnieXLiteContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.BackPressConfig;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostStyleUIDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.PageTitleBar;
import com.bytedance.sdk.xbridge.cn.runtime.depend.PopupConfig;
import com.bytedance.sdk.xbridge.cn.ui.utils.NaviUtils;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeMethodHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes26.dex */
public class xbridge3_Creator_x_setContainer {
    public static IDLXBridgeMethod create() {
        return new AbstractC1498350oz8() { // from class: X.0ozL
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return false;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                IContainer iContainer;
                String title;
                String titleColor;
                String navBarColor;
                String statusBarBgColor;
                String statusFontMode;
                String navBtnType;
                Number shouldFullScreen;
                Number disableMaskClickClose;
                Number enablePullDownClose;
                Number enableInterceptTouchEvent;
                Integer numValueOf;
                Window window;
                Integer numValueOf2;
                Integer numValueOf3;
                Integer numValueOf4;
                Integer numValueOf5;
                InterfaceC1498340oz7 popupInteraction;
                Number enableInterceptTouchEvent2;
                Number disableBackPress;
                Number shouldFullScreen2;
                String statusFontMode2;
                String statusBarBgColor2;
                Number shouldFullScreen3;
                String navBarColor2;
                String titleColor2;
                String title2;
                InterfaceC1498360oz9 params = (InterfaceC1498360oz9) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
                    return;
                }
                Activity activity = XBridgeMethodHelper.INSTANCE.getActivity(ownerActivity);
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                Number disableBackPress2 = null;
                if (contextProviderFactory == null || (iContainer = (IContainer) contextProviderFactory.provideInstance(IContainer.class)) == null || !(iContainer instanceof AnnieXLiteContainer)) {
                    iContainer = null;
                }
                boolean z = true;
                if (iContainer != null) {
                    if (iContainer instanceof InterfaceC1498490ozM) {
                        InterfaceC1498390ozC pageUI = params.getPageUI();
                        if (pageUI != null && (title2 = pageUI.getTitle()) != null) {
                            ((InterfaceC1498490ozM) iContainer).setTitle(title2);
                        }
                        InterfaceC1498390ozC pageUI2 = params.getPageUI();
                        if (pageUI2 != null && (titleColor2 = pageUI2.getTitleColor()) != null) {
                            ((InterfaceC1498490ozM) iContainer).LJIILL(titleColor2);
                        }
                        InterfaceC1498390ozC pageUI3 = params.getPageUI();
                        if (pageUI3 != null && (navBarColor2 = pageUI3.getNavBarColor()) != null) {
                            ((InterfaceC1498490ozM) iContainer).LJIIIIZZ(navBarColor2);
                        }
                        InterfaceC1498470ozK pageInteraction = params.getPageInteraction();
                        if (pageInteraction != null && (shouldFullScreen3 = pageInteraction.getShouldFullScreen()) != null) {
                            ((InterfaceC1498490ozM) iContainer).LJIIJ(!Intrinsics.areEqual((Object) shouldFullScreen3, (Object) 1));
                        }
                    }
                    if (iContainer instanceof InterfaceC1498500ozN) {
                        InterfaceC1498390ozC pageUI4 = params.getPageUI();
                        if (pageUI4 != null && (statusBarBgColor2 = pageUI4.getStatusBarBgColor()) != null) {
                            ((InterfaceC1498500ozN) iContainer).setStatusBarBgColor(statusBarBgColor2);
                        }
                        InterfaceC1498390ozC pageUI5 = params.getPageUI();
                        if (pageUI5 != null && (statusFontMode2 = pageUI5.getStatusFontMode()) != null) {
                            ((InterfaceC1498500ozN) iContainer).setStatusFontMode(statusFontMode2);
                        }
                        InterfaceC1498470ozK pageInteraction2 = params.getPageInteraction();
                        if (pageInteraction2 != null && (shouldFullScreen2 = pageInteraction2.getShouldFullScreen()) != null) {
                            ((InterfaceC1498500ozN) iContainer).LJ(Intrinsics.areEqual((Object) shouldFullScreen2, (Object) 1));
                        }
                    }
                    InterfaceC1498330oz6 commonInteraction = params.getCommonInteraction();
                    if (commonInteraction != null && (disableBackPress = commonInteraction.getDisableBackPress()) != null) {
                        iContainer.interceptBackPress(Intrinsics.areEqual((Object) disableBackPress, (Object) 1));
                    }
                    if ((iContainer instanceof IPopupContainer) && (popupInteraction = params.getPopupInteraction()) != null && (enableInterceptTouchEvent2 = popupInteraction.getEnableInterceptTouchEvent()) != null) {
                        ((IPopupContainer) iContainer).LIZLLL(Intrinsics.areEqual((Object) enableInterceptTouchEvent2, (Object) 1));
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1498380ozB.class)), null, 2, null);
                    return;
                }
                InterfaceC1498390ozC pageUI6 = params.getPageUI();
                if (pageUI6 != null) {
                    title = pageUI6.getTitle();
                } else {
                    title = null;
                }
                InterfaceC1498390ozC pageUI7 = params.getPageUI();
                if (pageUI7 != null) {
                    titleColor = pageUI7.getTitleColor();
                } else {
                    titleColor = null;
                }
                InterfaceC1498390ozC pageUI8 = params.getPageUI();
                if (pageUI8 != null) {
                    navBarColor = pageUI8.getNavBarColor();
                } else {
                    navBarColor = null;
                }
                InterfaceC1498390ozC pageUI9 = params.getPageUI();
                if (pageUI9 != null) {
                    statusBarBgColor = pageUI9.getStatusBarBgColor();
                } else {
                    statusBarBgColor = null;
                }
                InterfaceC1498390ozC pageUI10 = params.getPageUI();
                if (pageUI10 != null) {
                    statusFontMode = pageUI10.getStatusFontMode();
                } else {
                    statusFontMode = null;
                }
                InterfaceC1498470ozK pageInteraction3 = params.getPageInteraction();
                if (pageInteraction3 != null) {
                    navBtnType = pageInteraction3.getNavBtnType();
                } else {
                    navBtnType = null;
                }
                InterfaceC1498470ozK pageInteraction4 = params.getPageInteraction();
                if (pageInteraction4 != null) {
                    shouldFullScreen = pageInteraction4.getShouldFullScreen();
                } else {
                    shouldFullScreen = null;
                }
                InterfaceC1498340oz7 popupInteraction2 = params.getPopupInteraction();
                if (popupInteraction2 != null) {
                    disableMaskClickClose = popupInteraction2.getDisableMaskClickClose();
                } else {
                    disableMaskClickClose = null;
                }
                InterfaceC1498340oz7 popupInteraction3 = params.getPopupInteraction();
                if (popupInteraction3 != null) {
                    enablePullDownClose = popupInteraction3.getEnablePullDownClose();
                } else {
                    enablePullDownClose = null;
                }
                InterfaceC1498340oz7 popupInteraction4 = params.getPopupInteraction();
                if (popupInteraction4 != null) {
                    enableInterceptTouchEvent = popupInteraction4.getEnableInterceptTouchEvent();
                } else {
                    enableInterceptTouchEvent = null;
                }
                InterfaceC1498330oz6 commonInteraction2 = params.getCommonInteraction();
                if (commonInteraction2 != null) {
                    disableBackPress2 = commonInteraction2.getDisableBackPress();
                }
                PageTitleBar pageTitleBar = new PageTitleBar(title, C851740XMr.LIZLLL(titleColor), C851740XMr.LIZLLL(navBarColor), navBtnType);
                if (shouldFullScreen != null) {
                    numValueOf = Integer.valueOf(shouldFullScreen.intValue());
                } else {
                    numValueOf = null;
                }
                IContainer iContainerLIZ = C1498510ozO.LIZ(bridgeContext);
                if (iContainerLIZ != null) {
                    if (iContainerLIZ instanceof InterfaceC1498490ozM) {
                        InterfaceC1498490ozM interfaceC1498490ozM = (InterfaceC1498490ozM) iContainerLIZ;
                        String title3 = pageTitleBar.getTitle();
                        if (title3 != null) {
                            interfaceC1498490ozM.setTitle(title3);
                        }
                        String titleColor3 = pageTitleBar.getTitleColor();
                        if (titleColor3 != null) {
                            interfaceC1498490ozM.LJIILL(titleColor3);
                        }
                        String navBarColor3 = pageTitleBar.getNavBarColor();
                        if (navBarColor3 != null) {
                            interfaceC1498490ozM.LJIIIIZZ(navBarColor3);
                        }
                    }
                    if (iContainerLIZ instanceof InterfaceC1498500ozN) {
                        InterfaceC1498500ozN interfaceC1498500ozN = (InterfaceC1498500ozN) iContainerLIZ;
                        if (statusFontMode != null) {
                            interfaceC1498500ozN.setStatusFontMode(statusFontMode);
                        }
                        if (statusBarBgColor != null) {
                            interfaceC1498500ozN.setStatusBarBgColor(statusBarBgColor);
                        }
                    }
                    NaviUtils.LIZIZ(activity, statusFontMode, numValueOf);
                } else {
                    IContainer iContainerLIZIZ = C1498510ozO.LIZIZ(bridgeContext);
                    if (iContainerLIZIZ != null) {
                        if (iContainerLIZIZ instanceof InterfaceC1498500ozN) {
                            InterfaceC1498500ozN interfaceC1498500ozN2 = (InterfaceC1498500ozN) iContainerLIZIZ;
                            if (statusFontMode != null) {
                                interfaceC1498500ozN2.setStatusFontMode(statusFontMode);
                            }
                            if (statusBarBgColor != null) {
                                interfaceC1498500ozN2.setStatusBarBgColor(statusBarBgColor);
                            }
                        }
                    } else {
                        if (statusFontMode != null) {
                            if (activity != null) {
                                window = activity.getWindow();
                            } else {
                                window = null;
                            }
                            C851740XMr.LJII(activity, window, Intrinsics.areEqual("dark", statusFontMode));
                        }
                        C851740XMr.LJ(activity, statusBarBgColor);
                        IHostStyleUIDepend iHostStyleUIDependLJII = C0KVJ.LJII(bridgeContext);
                        if (iHostStyleUIDependLJII != null) {
                            iHostStyleUIDependLJII.setPageNaviStyle(bridgeContext, activity, pageTitleBar);
                        }
                        NaviUtils.LIZIZ(activity, statusFontMode, numValueOf);
                    }
                }
                if (disableMaskClickClose != null) {
                    numValueOf2 = Integer.valueOf(disableMaskClickClose.intValue());
                } else {
                    numValueOf2 = null;
                }
                if (enablePullDownClose != null) {
                    numValueOf3 = Integer.valueOf(enablePullDownClose.intValue());
                } else {
                    numValueOf3 = null;
                }
                if (enableInterceptTouchEvent != null) {
                    numValueOf4 = Integer.valueOf(enableInterceptTouchEvent.intValue());
                } else {
                    numValueOf4 = null;
                }
                NaviUtils.LIZ(bridgeContext, activity, new PopupConfig(numValueOf2, numValueOf3, numValueOf4));
                if (disableBackPress2 != null) {
                    numValueOf5 = Integer.valueOf(disableBackPress2.intValue());
                } else {
                    numValueOf5 = null;
                }
                Integer disableBackPress3 = new BackPressConfig(numValueOf5).getDisableBackPress();
                if (disableBackPress3 != null) {
                    int iIntValue = disableBackPress3.intValue();
                    IContainer iContainerLIZ2 = C1498510ozO.LIZ(bridgeContext);
                    if (iContainerLIZ2 != null) {
                        if (iIntValue != 1) {
                            z = false;
                        }
                        iContainerLIZ2.interceptBackPress(z);
                    } else if (activity instanceof AbsBulletContainerActivity) {
                        AbsBulletContainerActivity absBulletContainerActivity = (AbsBulletContainerActivity) activity;
                        if (iIntValue == 1) {
                            z = false;
                        }
                        absBulletContainerActivity.setCanBack(z);
                    }
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1498380ozB.class)), null, 2, null);
            }
        };
    }
}
