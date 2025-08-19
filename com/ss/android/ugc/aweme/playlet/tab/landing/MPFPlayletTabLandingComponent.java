package com.ss.android.ugc.aweme.playlet.tab.landing;

import X.C039G;
import X.C0O4K;
import X.C1023150ccg;
import X.C1067410dm4;
import X.C14EF;
import X.C1B2C;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.playlet.service.IPlayletTabService;
import com.ss.android.ugc.aweme.playlet.tab.PlayletOfflineCacheLoader;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MPFPlayletTabLandingComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public final C1023150ccg a = new IAccountService.ILoginOrLogoutListener() { // from class: X.0ccg
        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final String getListenerTag() {
            return "MPFPlayletTabLandingComponent";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final void onAccountResult(int i, boolean z, int i2, User user) {
            PlayletOfflineCacheLoader.reloadCache();
        }
    };

    static {
        ArrayList arrayList = new ArrayList(2);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFPlayletTabLandingComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        LifecycleOwner viewLifecycleOwner;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            IHomePageRouteService iHomePageRouteServiceLJIIIIZZ = HomePageRouteServiceImpl.LJIIIIZZ();
            if (iHomePageRouteServiceLJIIIIZZ != null) {
                Fragment fragment = getFragment();
                if (fragment != null) {
                    viewLifecycleOwner = fragment.getViewLifecycleOwner();
                } else {
                    viewLifecycleOwner = null;
                }
                iHomePageRouteServiceLJIIIIZZ.LJFF(viewLifecycleOwner, new C1B2C());
            }
            C1067410dm4 c1067410dm4 = C1067410dm4.LIZIZ;
            c1067410dm4.LIZJ(new C14EF() { // from class: X.0cce
                @Override // X.C14EF
                public final String LIZ() {
                    return "homepage_playlet_stream";
                }

                @Override // X.C14EF
                public final Map<String, String> LIZIZ(String schema) {
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    return LIZLLL(schema);
                }

                @Override // X.C14EF
                public final Map<String, String> LIZJ(String schema) {
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    return LIZLLL(schema);
                }

                public final Map<String, String> LIZLLL(String str) {
                    boolean z2;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (str.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        return linkedHashMap;
                    }
                    try {
                        Uri uri = Uri.parse(str);
                        if (TextUtils.isEmpty(uri.getQueryParameter("from"))) {
                            linkedHashMap.put("from", "cross_diversion_tag_homepage_hot");
                        }
                        String queryParameter = uri.getQueryParameter("group_id");
                        if (queryParameter == null) {
                            queryParameter = "";
                        }
                        IPlayletTabService.LIZ.getClass();
                        return linkedHashMap;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.tab.lan2.pro13.pla150", "pr", "java/lang/Exception", ProfileManager.VERSION);
                        linkedHashMap.put("from", "cross_diversion_tag_homepage_hot");
                        return linkedHashMap;
                    }
                }
            });
            c1067410dm4.LIZJ(new C14EF() { // from class: X.0ccc
                @Override // X.C14EF
                public final String LIZ() {
                    return "homepage_playlet_cinema";
                }

                @Override // X.C14EF
                public final Map<String, String> LIZIZ(String schema) {
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    return LIZLLL(schema);
                }

                @Override // X.C14EF
                public final Map<String, String> LIZJ(String schema) {
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    return LIZLLL(schema);
                }

                public final Map<String, String> LIZLLL(String str) {
                    boolean z2;
                    long jLongValue;
                    float f;
                    Long lSafeToLong;
                    Long lSafeToLong2;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (str.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        return linkedHashMap;
                    }
                    try {
                        Uri uri = Uri.parse(str);
                        if (TextUtils.isEmpty(uri.getQueryParameter("from"))) {
                            linkedHashMap.put("from", "cross_diversion_tag_homepage_hot");
                        }
                        String queryParameter = uri.getQueryParameter("group_id");
                        if (queryParameter == null) {
                            queryParameter = "";
                        }
                        String queryParameter2 = uri.getQueryParameter("video_play_current_duration");
                        long jLongValue2 = -1;
                        if (queryParameter2 != null && (lSafeToLong2 = IMExtKt.safeToLong(queryParameter2)) != null) {
                            jLongValue = lSafeToLong2.longValue();
                        } else {
                            jLongValue = -1;
                        }
                        String queryParameter3 = uri.getQueryParameter("video_play_total_duration");
                        if (queryParameter3 != null && (lSafeToLong = IMExtKt.safeToLong(queryParameter3)) != null) {
                            jLongValue2 = lSafeToLong.longValue();
                        }
                        if (jLongValue > 0 && jLongValue2 > 0) {
                            if (jLongValue >= jLongValue2) {
                                f = 0.0f;
                            } else {
                                f = (jLongValue * 100.0f) / jLongValue2;
                            }
                        } else {
                            f = -1.0f;
                        }
                        linkedHashMap.put("group_id", queryParameter);
                        return linkedHashMap;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.tab.lan2.pro13.pla103", "pr", "java/lang/Exception", ProfileManager.VERSION);
                        linkedHashMap.put("from", "cross_diversion_tag_homepage_hot");
                        return linkedHashMap;
                    }
                }
            });
            AccountProxyService.get().addLoginOrLogoutListener(this.a);
            return;
        }
        if (i == 102) {
            AccountProxyService.get().removeLoginOrLogoutListener(this.a);
        }
    }
}
