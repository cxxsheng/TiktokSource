package com.ss.android.ugc.aweme.ad_xplayer_api;

import X.C19766412Ff;
import X.InterfaceC1314020kBp;
import X.InterfaceC19767012Fl;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public interface AdXPlayerService {
    public static final Companion Companion = Companion.$$INSTANCE;

    void clearXPlayerEventListener();

    InterfaceC19767012Fl getAdXPlayerContainer();

    C19766412Ff getAdXPlayerModel();

    void onReceiveXPlayerData(String str, String str2);

    InterfaceC1314020kBp provideAdXGroundEntrance(Activity activity, C19766412Ff c19766412Ff, boolean z);

    void setAdXPlayerEnterFrom(int i);

    void trackDownLoadInner();

    /* loaded from: classes22.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static AdXPlayerService instance;

        public final synchronized AdXPlayerService get() {
            AdXPlayerService adXPlayerServiceCreate;
            adXPlayerServiceCreate = instance;
            if (adXPlayerServiceCreate == null) {
                adXPlayerServiceCreate = create();
                instance = adXPlayerServiceCreate;
            }
            return adXPlayerServiceCreate;
        }

        private final AdXPlayerService create() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.ad_xplayer_impl.service_impl.AdXPlayerServiceImpl").getConstructor(new Class[0]).newInstance(new Object[0]);
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService");
                return (AdXPlayerService) objNewInstance;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_1.adx7", "c", "java/lang/Exception", ProfileManager.VERSION);
                return new AdXPlayerService() { // from class: X.12Fn
                    @Override // com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService
                    public final void clearXPlayerEventListener() {
                    }

                    @Override // com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService
                    public final C19766412Ff getAdXPlayerModel() {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService
                    public final void onReceiveXPlayerData(String str, String str2) {
                    }

                    @Override // com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService
                    public final void setAdXPlayerEnterFrom(int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService
                    public final void trackDownLoadInner() {
                    }

                    @Override // com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService
                    public final InterfaceC19767012Fl getAdXPlayerContainer() {
                        return new InterfaceC19767012Fl() { // from class: X.12Fr
                            @Override // X.InterfaceC19767012Fl
                            public final void AA(String code) {
                                Intrinsics.checkNotNullParameter(code, "code");
                            }

                            @Override // X.InterfaceC19767012Fl
                            public final void AI(Activity activity) {
                                Intrinsics.checkNotNullParameter(activity, "activity");
                            }

                            @Override // X.InterfaceC19767012Fl
                            public final void G3(boolean z) {
                            }

                            @Override // X.InterfaceC19767012Fl
                            public final void LLLLLJLJLL(RunnableC1569800qqN backTask) {
                                Intrinsics.checkNotNullParameter(backTask, "backTask");
                            }

                            @Override // X.InterfaceC19767012Fl
                            public final boolean Nw() {
                                return false;
                            }

                            @Override // X.InterfaceC19767012Fl
                            public final void close() {
                            }

                            @Override // X.InterfaceC19767012Fl
                            public final void gc(int i) {
                            }

                            @Override // X.InterfaceC19767012Fl
                            public final void onPause() {
                            }

                            @Override // X.InterfaceC19767012Fl
                            public final void onResume() {
                            }

                            @Override // X.InterfaceC19767012Fl
                            public final void release() {
                            }

                            @Override // X.InterfaceC19767012Fl
                            public final void tq() {
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService
                    public final InterfaceC1314020kBp provideAdXGroundEntrance(Activity activity, C19766412Ff adModel, boolean z) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(adModel, "adModel");
                        return new InterfaceC1314020kBp() { // from class: X.12Fu
                            @Override // X.InterfaceC1314020kBp
                            public final void LIZ() {
                            }

                            @Override // X.InterfaceC1314020kBp
                            public final void LIZIZ(boolean z2) {
                            }

                            @Override // X.InterfaceC1314020kBp
                            public final void LIZJ() {
                            }

                            @Override // X.InterfaceC1314020kBp
                            public final void bind() {
                            }

                            @Override // X.InterfaceC1314020kBp
                            public final void onPageSelected() {
                            }

                            @Override // X.InterfaceC1314020kBp
                            public final void unbind() {
                            }
                        };
                    }
                };
            }
        }
    }
}
