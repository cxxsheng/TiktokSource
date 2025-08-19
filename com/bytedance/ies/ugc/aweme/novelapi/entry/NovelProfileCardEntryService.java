package com.bytedance.ies.ugc.aweme.novelapi.entry;

import O.O;
import X.C1279900jIn;
import X.C19408410pj;
import X.C19411410qD;
import X.InterfaceC19407610pb;
import X.InterfaceC19408910po;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.RouterService_extension;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class NovelProfileCardEntryService implements InterfaceC19407610pb {
    public static final Lazy<NovelProfileCardEntryService> a = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(27));

    public static final class a {
    }

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    /* loaded from: classes40.dex */
    public static final class b implements InterfaceC19408910po {
        @Override // X.InterfaceC19408910po
        public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2) {
        }

        @Override // X.InterfaceC19408910po
        public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj, CardReportEvent cardReportEvent) {
            return null;
        }

        @Override // X.InterfaceC19408910po
        public final /* synthetic */ void LJ(C19408410pj c19408410pj, C19411410qD c19411410qD) {
        }

        @Override // X.InterfaceC19408910po
        public final /* synthetic */ void LJI(C19408410pj c19408410pj, C19411410qD c19411410qD) {
        }

        @Override // X.InterfaceC19408910po
        public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView) {
        }

        @Override // X.InterfaceC19408910po
        public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
            iProfileCardEntryView.LIZJ(c19408410pj);
        }

        @Override // X.InterfaceC19408910po
        public final void LJII(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z) throws JSONException {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("visible :");
            sb.append(z);
            ALog.d("NovelProfileCardEntryService", StringBuilderCache.release(sb));
            if (z) {
                C1279900jIn.LIZ("show_mine_novel_tab", new JSONObject());
            }
        }

        @Override // X.InterfaceC19408910po
        public final boolean LJFF(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) throws JSONException {
            CardEntry cardEntry;
            ALog.d("NovelProfileCardEntryService", "onCardClick: ");
            if (iProfileCardEntryView != null && iProfileCardEntryView.getContext() != null && c19408410pj != null && (cardEntry = c19408410pj.LIZLLL) != null) {
                try {
                    OfgToken ofgToken = new OfgToken(ClientKey.Novel);
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(iProfileCardEntryView.getContext(), cardEntry.gotoUrl);
                    Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
                    RouterService_extension.open(smartRouteBuildRoute, ofgToken);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.nov1.ent53.NovelProfileCardEntryService$initCardEntry$1", "ocarcl", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("NovelProfileCardEntryService", O.C("[onCardClick] ", th.getMessage()));
                }
            }
            C1279900jIn.LIZ("click_mine_novel_tab", new JSONObject());
            return true;
        }

        @Override // X.InterfaceC19408910po
        public final void LJIIIZ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2, int i) throws JSONException {
            String str;
            CardEntry cardEntry;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageVisibleChanged: cardVisible:");
            sb.append(z);
            sb.append("  pageVisible:");
            sb.append(z2);
            sb.append("   changeType:");
            sb.append(i);
            sb.append("    ");
            if (c19408410pj != null && (cardEntry = c19408410pj.LIZLLL) != null) {
                str = cardEntry.title;
            } else {
                str = null;
            }
            sb.append(str);
            ALog.d("NovelProfileCardEntryService", StringBuilderCache.release(sb));
            if (z && z2 && i == 1) {
                C1279900jIn.LIZ("show_mine_novel_tab", new JSONObject());
            }
        }
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LIZJ(c19408410pj);
        }
        return new b();
    }
}
