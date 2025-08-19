package com.bytedance.sdk.openadsdk.api.plugin;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.CSJAdError;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.TTPluginListener;
import com.bytedance.sdk.openadsdk.common.CommonListener;
import com.bytedance.sdk.openadsdk.downloadnew.core.ExitInstallListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes3.dex */
public final class yv implements TTAdManager {
    public static final yv yv = new yv();
    public volatile TTAdManager fo;

    public interface fo<T> {
        void yv(InterfaceC0126yv<T> interfaceC0126yv);
    }

    /* renamed from: com.bytedance.sdk.openadsdk.api.plugin.yv$yv, reason: collision with other inner class name */
    public interface InterfaceC0126yv<T> {
        void yv(T t2);
    }

    public interface z<T> extends InterfaceC0126yv<T> {
        void yv();
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdManager
    public String getSDKVersion() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdManager
    public String getPluginVersion() {
        if (this.fo != null) {
            return this.fo.getPluginVersion();
        }
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdManager
    public int getThemeStatus() {
        if (this.fo != null) {
            return this.fo.getThemeStatus();
        }
        return 0;
    }

    public void yv(TTAdManager tTAdManager) {
        this.fo = tTAdManager;
    }

    /* loaded from: classes50.dex */
    public static final class b implements TTAdNative {
        public fo<TTAdNative> yv;

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadInteractionExpressAd(AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
        }

        public b(fo<TTAdNative> foVar) {
            this.yv = foVar;
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadBannerExpressAd(final AdSlot adSlot, final TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
            yv(nativeExpressAdListener, new InterfaceC0126yv<TTAdNative>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.b.4
                @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
                public void yv(TTAdNative tTAdNative) {
                    tTAdNative.loadBannerExpressAd(adSlot, nativeExpressAdListener);
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadDrawFeedAd(final AdSlot adSlot, final TTAdNative.DrawFeedAdListener drawFeedAdListener) {
            yv(drawFeedAdListener, new InterfaceC0126yv<TTAdNative>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.b.6
                @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
                public void yv(TTAdNative tTAdNative) {
                    tTAdNative.loadDrawFeedAd(adSlot, drawFeedAdListener);
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadExpressDrawFeedAd(final AdSlot adSlot, final TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
            yv(nativeExpressAdListener, new InterfaceC0126yv<TTAdNative>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.b.3
                @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
                public void yv(TTAdNative tTAdNative) {
                    tTAdNative.loadExpressDrawFeedAd(adSlot, nativeExpressAdListener);
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadFeedAd(final AdSlot adSlot, final TTAdNative.FeedAdListener feedAdListener) {
            yv(feedAdListener, new InterfaceC0126yv<TTAdNative>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.b.1
                @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
                public void yv(TTAdNative tTAdNative) {
                    tTAdNative.loadFeedAd(adSlot, feedAdListener);
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadFullScreenVideoAd(final AdSlot adSlot, final TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
            yv(fullScreenVideoAdListener, new InterfaceC0126yv<TTAdNative>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.b.12
                @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
                public void yv(TTAdNative tTAdNative) {
                    tTAdNative.loadFullScreenVideoAd(adSlot, fullScreenVideoAdListener);
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadNativeAd(final AdSlot adSlot, final TTAdNative.NativeAdListener nativeAdListener) {
            yv(nativeAdListener, new InterfaceC0126yv<TTAdNative>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.b.7
                @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
                public void yv(TTAdNative tTAdNative) {
                    tTAdNative.loadNativeAd(adSlot, nativeAdListener);
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadNativeExpressAd(final AdSlot adSlot, final TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
            yv(nativeExpressAdListener, new InterfaceC0126yv<TTAdNative>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.b.2
                @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
                public void yv(TTAdNative tTAdNative) {
                    tTAdNative.loadNativeExpressAd(adSlot, nativeExpressAdListener);
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadRewardVideoAd(final AdSlot adSlot, final TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
            yv(rewardVideoAdListener, new InterfaceC0126yv<TTAdNative>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.b.11
                @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
                public void yv(TTAdNative tTAdNative) {
                    tTAdNative.loadRewardVideoAd(adSlot, rewardVideoAdListener);
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadStream(final AdSlot adSlot, final TTAdNative.FeedAdListener feedAdListener) {
            yv(feedAdListener, new InterfaceC0126yv<TTAdNative>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.b.5
                @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
                public void yv(TTAdNative tTAdNative) {
                    tTAdNative.loadStream(adSlot, feedAdListener);
                }
            });
        }

        private final void yv(TTAdNative.CSJSplashAdListener cSJSplashAdListener, InterfaceC0126yv<TTAdNative> interfaceC0126yv) {
            try {
                this.yv.yv(interfaceC0126yv);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.api.plu.yv$b", "yv", "java/lang/Throwable", ProfileManager.VERSION);
                if (cSJSplashAdListener != null) {
                    cSJSplashAdListener.onSplashLoadFail(new CSJAdError(4202, O.C("Load ad failed: ", th.getMessage())));
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadSplashAd(final AdSlot adSlot, final TTAdNative.SplashAdListener splashAdListener) {
            yv(splashAdListener, new InterfaceC0126yv<TTAdNative>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.b.10
                @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
                public void yv(TTAdNative tTAdNative) {
                    tTAdNative.loadSplashAd(adSlot, splashAdListener);
                }
            });
        }

        private final void yv(CommonListener commonListener, InterfaceC0126yv<TTAdNative> interfaceC0126yv) {
            try {
                this.yv.yv(interfaceC0126yv);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.api.plu.yv$b", "yv", "java/lang/Throwable", ProfileManager.VERSION);
                if (commonListener != null) {
                    commonListener.onError(4202, O.C("Load ad failed: ", th.getMessage()));
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadSplashAd(final AdSlot adSlot, final TTAdNative.SplashAdListener splashAdListener, final int i) {
            yv(splashAdListener, new InterfaceC0126yv<TTAdNative>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.b.8
                @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
                public void yv(TTAdNative tTAdNative) {
                    tTAdNative.loadSplashAd(adSlot, splashAdListener, i);
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadSplashAd(final AdSlot adSlot, final TTAdNative.CSJSplashAdListener cSJSplashAdListener, final int i) {
            yv(cSJSplashAdListener, new InterfaceC0126yv<TTAdNative>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.b.9
                @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
                public void yv(TTAdNative tTAdNative) {
                    tTAdNative.loadSplashAd(adSlot, cSJSplashAdListener, i);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdManager
    public TTAdNative createAdNative(Context context) {
        return new b(new AnonymousClass1(new WeakReference(context)));
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdManager
    public String getBiddingToken(AdSlot adSlot) {
        if (this.fo != null) {
            return this.fo.getBiddingToken(adSlot);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdManager
    public void requestPermissionIfNecessary(final Context context) {
        call(new InterfaceC0126yv<TTAdManager>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.6
            @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
            public void yv(TTAdManager tTAdManager) {
                tTAdManager.requestPermissionIfNecessary(context);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdManager
    public void setThemeStatus(final int i) {
        call(new InterfaceC0126yv<TTAdManager>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.7
            @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
            public void yv(TTAdManager tTAdManager) {
                yv.this.fo.setThemeStatus(i);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdManager
    public void unregister(final Object obj) {
        call(new InterfaceC0126yv<TTAdManager>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.3
            @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
            public void yv(TTAdManager tTAdManager) {
                tTAdManager.unregister(obj);
            }
        });
    }

    /* renamed from: com.bytedance.sdk.openadsdk.api.plugin.yv$1, reason: invalid class name */
    public class AnonymousClass1 implements fo<TTAdNative> {
        public final /* synthetic */ WeakReference fo;
        public TTAdNative yv;

        @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.fo
        public void yv(final InterfaceC0126yv<TTAdNative> interfaceC0126yv) {
            TTAdNative tTAdNative = this.yv;
            if (tTAdNative != null) {
                interfaceC0126yv.yv(tTAdNative);
            } else {
                yv.this.call(new InterfaceC0126yv<TTAdManager>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.1.1
                    @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
                    public void yv(TTAdManager tTAdManager) {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        anonymousClass1.yv = tTAdManager.createAdNative((Context) anonymousClass1.fo.get());
                        interfaceC0126yv.yv(AnonymousClass1.this.yv);
                    }
                });
            }
        }

        public AnonymousClass1(WeakReference weakReference) {
            this.fo = weakReference;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void call(final InterfaceC0126yv<TTAdManager> interfaceC0126yv) {
        if (this.fo != null) {
            try {
                interfaceC0126yv.yv(this.fo);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.api.plu.yv", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                com.bytedance.sdk.openadsdk.api.fo.b("PluginDefaultAdManager", O.C("Unexpected manager call error: ", th.getMessage()));
                aq.yv(th);
                return;
            }
        }
        ScheduledExecutorService scheduledExecutorService = c.yv;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.submit(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (yv.this.fo != null) {
                            interfaceC0126yv.yv(yv.this.fo);
                            return;
                        }
                        InterfaceC0126yv interfaceC0126yv2 = interfaceC0126yv;
                        if (interfaceC0126yv2 instanceof z) {
                            ((z) interfaceC0126yv2).yv();
                        }
                        com.bytedance.sdk.openadsdk.api.fo.b("PluginDefaultAdManager", "Not ready, no manager");
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.sd.openadsdk.api.plu.yv$8", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        com.bytedance.sdk.openadsdk.api.fo.b("PluginDefaultAdManager", O.C("Unexpected manager call error: ", th2.getMessage()));
                        aq.yv(th2);
                    }
                }
            });
        } else {
            com.bytedance.sdk.openadsdk.api.fo.b("PluginDefaultAdManager", "Not ready, no executor");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdManager
    public void register(final Object obj) {
        final Object objYv;
        if (obj instanceof TTPluginListener) {
            TTPluginListener tTPluginListener = (TTPluginListener) obj;
            objYv = aq.yv(TTAppContextHolder.getContext()).yv(tTPluginListener.packageName(), tTPluginListener.config());
        } else {
            objYv = obj;
        }
        call(new InterfaceC0126yv<TTAdManager>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.2
            @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
            public void yv(TTAdManager tTAdManager) {
                tTAdManager.register(objYv);
                if (obj instanceof TTPluginListener) {
                    aq.yv(TTAppContextHolder.getContext()).yv((TTPluginListener) obj);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdManager
    public boolean tryShowInstallDialogWhenExit(Activity activity, ExitInstallListener exitInstallListener) {
        if (this.fo != null && this.fo.tryShowInstallDialogWhenExit(activity, exitInstallListener)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdManager
    public <T> T getExtra(final Class<T> cls, final Bundle bundle) {
        if (this.fo != null) {
            return (T) this.fo.getExtra(cls, bundle);
        }
        if (cls == Bundle.class && bundle != null && bundle.getInt("action", 0) == 1) {
            call(new z<TTAdManager>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.4
                @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.z
                public void yv() {
                    rh.yv(bundle);
                }

                @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
                public void yv(TTAdManager tTAdManager) {
                    tTAdManager.getExtra(cls, bundle);
                }
            });
            return null;
        }
        call(new InterfaceC0126yv<TTAdManager>() { // from class: com.bytedance.sdk.openadsdk.api.plugin.yv.5
            @Override // com.bytedance.sdk.openadsdk.api.plugin.yv.InterfaceC0126yv
            public void yv(TTAdManager tTAdManager) {
                tTAdManager.getExtra(cls, bundle);
            }
        });
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdManager
    public String getBiddingToken(AdSlot adSlot, boolean z2, int i) {
        if (this.fo != null) {
            return this.fo.getBiddingToken(adSlot, z2, i);
        }
        return null;
    }
}
