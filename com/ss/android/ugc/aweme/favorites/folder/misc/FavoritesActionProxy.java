package com.ss.android.ugc.aweme.favorites.folder.misc;

import X.AbstractC21647719h2;
import X.AnonymousClass1463;
import X.C10GD;
import X.C10GE;
import X.C10GF;
import X.C10GH;
import X.C10H8;
import X.C10IC;
import X.C19252910Ds;
import X.C19253310Dw;
import X.C19266210Iv;
import X.C2002107m4;
import X.C565630M0g;
import X.InterfaceC1340780ksz;
import X.InterfaceC1681770tky;
import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesActionProxy;
import com.ss.android.ugc.aweme.favorites.folder.step.StepAfterVideoFavoredLikeOnline;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FavoritesActionProxy {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJ() {
        C10GE c10geLIZ = C19252910Ds.LIZ();
        final List<? extends Aweme> list = c10geLIZ.LJ;
        final List<String> list2 = c10geLIZ.LIZLLL;
        EventBusWrapper.post(new Object(list, list2) { // from class: X.0kO5
            public final List<Aweme> LIZ;
            public final List<String> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(list, "itemList");
                Intrinsics.checkNotNullParameter(list2, "itemIds");
                this.LIZ = list;
                this.LIZIZ = list2;
            }
        });
    }

    public static C10GH LIZ(boolean z) {
        if (!z) {
            if (Keva.getRepo("fav_folder_repo").getInt("fav_folder_hint_show_count", 0) >= 0) {
                StepAfterVideoFavoredLikeOnline stepAfterVideoFavoredLikeOnline = StepAfterVideoFavoredLikeOnline.LJFF;
                FavoritesExternalKt.LIZ(stepAfterVideoFavoredLikeOnline, null, null, null, AFLambdaS336S0000000_38.get$arr$(244));
                return FavoritesExternalKt.LJFF(stepAfterVideoFavoredLikeOnline);
            }
            Keva.getRepo("fav_folder_repo").storeInt("fav_folder_hint_show_count", Keva.getRepo("fav_folder_repo").getInt("fav_folder_hint_show_count", 0) + 1);
        }
        C10IC c10ic = C10IC.LJFF;
        FavoritesExternalKt.LIZ(c10ic, null, null, AFLambdaS336S0000000_38.get$arr$(247), AFLambdaS336S0000000_38.get$arr$(248));
        C19266210Iv c19266210Iv = C19266210Iv.LJFF;
        FavoritesExternalKt.LIZ(c19266210Iv, null, null, new ALambdaS869S0100000_38(c10ic, 198), AFLambdaS336S0000000_38.get$arr$(246));
        return FavoritesExternalKt.LJFF(c19266210Iv);
    }

    public static void LIZIZ(Function0 onSuccessAction) {
        Intrinsics.checkNotNullParameter(onSuccessAction, "onSuccessAction");
        C10GE c10ge = C19253310Dw.LIZ;
        C10GE c10geLIZ = C10GF.LIZ();
        c10geLIZ.LIZIZ = "favorite_tab";
        c10geLIZ.LIZJ = "favorite_tab";
        c10geLIZ.LJIILIIL = true;
        c10geLIZ.LIZ(CollectionsKt__CollectionsKt.emptyList());
        C10GD c10gd = C10GD.LJFF;
        FavoritesExternalKt.LIZ(c10gd, new ALambdaS563S0200000_38(onSuccessAction, (Function0<Unit>) c10geLIZ, (C10GE) 15), null, null, AFLambdaS336S0000000_38.get$arr$(245));
        Intrinsics.checkNotNullParameter(c10gd, "<set-?>");
        c10geLIZ.LIZ = c10gd;
        C19253310Dw.LIZ = c10geLIZ;
        c10geLIZ.LIZ.LJ();
        C10H8.LIZIZ();
    }

    public static boolean LIZJ(final String aid, final String authorId, final String enterFrom, final boolean z) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            return false;
        }
        C10GE c10ge = C19253310Dw.LIZ;
        if (C19253310Dw.LIZIZ == null) {
            FavoritesApiWrapper.LIZIZ(0, 8).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(166), 43), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(316), 43));
            CrashlyticsWrapper.log("FavoritesActionProxy", "globalFolders is null");
        }
        C10GE c10geLIZ = C19252910Ds.LIZ();
        c10geLIZ.getClass();
        c10geLIZ.LIZIZ = enterFrom;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.10GK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str = enterFrom;
                boolean z2 = z;
                String str2 = aid;
                String str3 = authorId;
                C10GE c10ge2 = C19253310Dw.LIZ;
                C10GE c10geLIZ2 = C10GF.LIZ();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c10geLIZ2.LIZIZ = str;
                c10geLIZ2.LIZJ = str;
                c10geLIZ2.LJIJJ = z2;
                c10geLIZ2.LIZ(CollectionsKt__CollectionsJVMKt.listOf(str2));
                C10GH c10ghLIZ = FavoritesActionProxy.LIZ(z2);
                Intrinsics.checkNotNullParameter(c10ghLIZ, "<set-?>");
                c10geLIZ2.LIZ = c10ghLIZ;
                Bundle bundle = new Bundle();
                bundle.putString("author_id", str3);
                c10geLIZ2.LJIIZILJ = bundle;
                C19253310Dw.LIZ = c10geLIZ2;
                c10geLIZ2.LIZ.LJ();
            }
        });
        return true;
    }

    public static boolean LIZLLL(final Aweme aweme, final String aid, final String enterFrom, final boolean z, final String str, final InterfaceC1340780ksz interfaceC1340780ksz, final Bundle bundle) {
        final boolean z2;
        FragmentActivity fragmentActivity;
        Aweme awemeAl1;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (C19252910Ds.LIZ().LJIIZILJ.getBoolean("from_long_press")) {
            CrashlyticsWrapper.log("QuickPopupWindow", "onFavoriteSuccess, from long press");
            C19252910Ds.LIZ().LJIIZILJ.remove("from_long_press");
            return true;
        }
        if (C19252910Ds.LIZ().LJIIZILJ.getBoolean("from_collect_folder")) {
            CrashlyticsWrapper.log("QuickPopupWindow", "onFavoriteSuccess, from collect folder");
            C19252910Ds.LIZ().LJIIZILJ.remove("from_collect_folder");
            return true;
        }
        C10GE c10ge = C19253310Dw.LIZ;
        if (C19253310Dw.LIZIZ != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        C10GE c10geLIZ = C19252910Ds.LIZ();
        c10geLIZ.getClass();
        c10geLIZ.LIZIZ = enterFrom;
        if (C19253310Dw.LIZIZ == null) {
            FavoritesApiWrapper.LIZIZ(0, 8).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(167), 43), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(317), 43));
            CrashlyticsWrapper.log("FavoritesActionProxy", "globalFolders is null");
        }
        Activity topResumeActivity = AppMonitor.INSTANCE.getTopResumeActivity();
        if ((topResumeActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topResumeActivity) != null) {
            AbstractC21647719h2.w.getClass();
            Fragment fragmentRl1 = C565630M0g.LIZ(fragmentActivity).Rl1();
            if (((fragmentActivity instanceof AnonymousClass1463) || (fragmentRl1 instanceof InterfaceC1681770tky)) && ((aweme == null || !aweme.isLive()) && !Intrinsics.areEqual(enterFrom, "enter_from_dialog") && ((awemeAl1 = C2002107m4.al1(fragmentActivity)) == null || !Intrinsics.areEqual(awemeAl1.getAid(), aid)))) {
                return false;
            }
            ThreadUtils.runOnUiThread(new Runnable(aid, interfaceC1340780ksz, enterFrom, z, str, bundle, z2) { // from class: X.10Iz
                public CallbackRunnable _d_p;
                public final /* synthetic */ String b;
                public final /* synthetic */ InterfaceC1340780ksz c;
                public final /* synthetic */ String d;
                public final /* synthetic */ boolean e;
                public final /* synthetic */ Bundle f;
                public final /* synthetic */ boolean g;

                {
                    this.f = bundle;
                    this.g = z2;
                }

                /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
                
                    if (r7 != null) goto L20;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 468
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC19266610Iz.run():void");
                }
            });
            return true;
        }
        return false;
    }
}
