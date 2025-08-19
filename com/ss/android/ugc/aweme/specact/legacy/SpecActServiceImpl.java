package com.ss.android.ugc.aweme.specact.legacy;

import X.AbstractC1548420qHt;
import X.C09E0;
import X.C0W45;
import X.C1139970ff6;
import X.C1140990fgk;
import X.C1149970fvE;
import X.C1FOJ;
import X.C2184181ATl;
import X.C2249061Cth;
import X.InterfaceC1140980fgj;
import X.InterfaceC2184161ATj;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.specact.interactVideo.FeedRedPacketManager;
import com.ss.android.ugc.aweme.specact.interactVideo.LastActivityVideoResource;
import com.ss.android.ugc.aweme.specact.mesentra.MessageEntranceManager;
import com.ss.android.ugc.aweme.specact.mesentra.PullExtendLayout;
import java.lang.ref.SoftReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SpecActServiceImpl implements ISpecActService {
    public static volatile SpecActServiceImpl LIZIZ;
    public final MessageEntranceManager LIZ = new MessageEntranceManager();

    public static SpecActServiceImpl LJIILL() {
        if (LIZIZ == null) {
            synchronized (SpecActServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SpecActServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LIZ() {
        this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJIILIIL() {
        this.LIZ.LJIILIIL();
    }

    public static ISpecActService LJIILJJIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISpecActService.class, false);
        if (serviceFromMap != null) {
            return (ISpecActService) serviceFromMap;
        }
        return LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJI(C2184181ATl[] c2184181ATlArr) {
        this.LIZ.LJI(c2184181ATlArr);
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LIZJ(LifecycleOwner mainPageFragment) {
        Intrinsics.checkNotNullParameter(mainPageFragment, "mainPageFragment");
        this.LIZ.LIZJ(mainPageFragment);
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJ(PullExtendLayout pullExtendLayout) {
        Intrinsics.checkNotNullParameter(pullExtendLayout, "pullExtendLayout");
        this.LIZ.LJ(pullExtendLayout);
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJFF(View mainBottomTab) {
        Intrinsics.checkNotNullParameter(mainBottomTab, "mainBottomTab");
        this.LIZ.LJFF(mainBottomTab);
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJIIJJI(LifecycleOwner messageFragment) {
        Intrinsics.checkNotNullParameter(messageFragment, "messageFragment");
        this.LIZ.LJIIJJI(messageFragment);
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJIIL(InterfaceC2184161ATj messageTabView) {
        Intrinsics.checkNotNullParameter(messageTabView, "messageTabView");
        this.LIZ.LJIIL(messageTabView);
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJII(InterfaceC1140980fgj callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FeedRedPacketManager.LIZ.getClass();
        ((ArrayList) FeedRedPacketManager.LJFF).add(new SoftReference(callback));
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJIIIZ(final C1140990fgk[] c1140990fgkArr) {
        FeedRedPacketManager.LIZ.getClass();
        if (c1140990fgkArr != null) {
            for (C1140990fgk c1140990fgk : c1140990fgkArr) {
                if (!TextUtils.isEmpty(c1140990fgk.LIZ())) {
                    Map<String, C1140990fgk> map = FeedRedPacketManager.LJ;
                    String strLIZ = c1140990fgk.LIZ();
                    Intrinsics.checkNotNull(strLIZ);
                    map.put(strLIZ, c1140990fgk);
                }
            }
        }
        Task.callInBackground(new Callable() { // from class: X.0fgf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1140990fgk[] c1140990fgkArr2 = c1140990fgkArr;
                if (c1140990fgkArr2 != null && c1140990fgkArr2.length != 0) {
                    try {
                        FeedRedPacketManager.LIZ.getClass();
                        Lazy lazy = FeedRedPacketManager.LIZJ;
                        ((Keva) lazy.getValue()).storeString("keva_key_last_activity_data", C09E0.LIZ().toJson(new LastActivityVideoResource(c1140990fgkArr)));
                        String[] stringArray = ((Keva) lazy.getValue()).getStringArray("keva_key_activity_list", new String[0]);
                        ArrayList arrayList = new ArrayList();
                        C1140990fgk[] c1140990fgkArr3 = c1140990fgkArr;
                        ArrayList arrayList2 = new ArrayList();
                        for (C1140990fgk c1140990fgk2 : c1140990fgkArr3) {
                            if (c1140990fgk2.LIZ() != null) {
                                arrayList2.add(c1140990fgk2);
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            String strLIZ2 = ((C1140990fgk) it.next()).LIZ();
                            Intrinsics.checkNotNull(strLIZ2);
                            arrayList.add(strLIZ2);
                        }
                        FeedRedPacketManager feedRedPacketManager = FeedRedPacketManager.LIZ;
                        Intrinsics.checkNotNull(stringArray);
                        List list = ArraysKt___ArraysKt.toList(stringArray);
                        feedRedPacketManager.getClass();
                        if (FeedRedPacketManager.LIZ(list, arrayList)) {
                            if (System.currentTimeMillis() - FeedRedPacketManager.LIZIZ >= TimeUnit.HOURS.toMillis(1L)) {
                                final C1140990fgk[] c1140990fgkArr4 = c1140990fgkArr;
                                FeedRedPacketManager.LIZIZ = System.currentTimeMillis();
                                Task.callInBackground(new Callable() { // from class: X.0fgh
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        ((LinkedHashMap) FeedRedPacketManager.LIZLLL).clear();
                                        for (C1140990fgk c1140990fgk3 : c1140990fgkArr4) {
                                            if (!TextUtils.isEmpty(c1140990fgk3.LIZ()) && !TextUtils.isEmpty(c1140990fgk3.LIZLLL()) && !TextUtils.isEmpty(c1140990fgk3.LJ())) {
                                                String strLIZ3 = c1140990fgk3.LIZ();
                                                Intrinsics.checkNotNull(strLIZ3);
                                                String strLJ = c1140990fgk3.LJ();
                                                Intrinsics.checkNotNull(strLJ);
                                                ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(strLJ);
                                                String strLIZLLL = c1140990fgk3.LIZLLL();
                                                Intrinsics.checkNotNull(strLIZLLL);
                                                C1139970ff6 c1139970ff6 = new C1139970ff6(strLIZ3, arrayListArrayListOf, strLIZLLL, c1140990fgk3.LJIIIIZZ());
                                                Map<String, C1139970ff6> map2 = FeedRedPacketManager.LIZLLL;
                                                String strLIZ4 = c1140990fgk3.LIZ();
                                                Intrinsics.checkNotNull(strLIZ4);
                                                map2.put(strLIZ4, c1139970ff6);
                                                Context contextLIZ = C1891780zDh.LIZ();
                                                Intrinsics.checkNotNullExpressionValue(contextLIZ, "getContext(...)");
                                                c1139970ff6.LJIIIIZZ(contextLIZ, new InterfaceC1139990ff8() { // from class: X.0fgg
                                                    @Override // X.InterfaceC1139990ff8
                                                    public final void onSuccess(String activityId) {
                                                        Intrinsics.checkNotNullParameter(activityId, "activityId");
                                                    }

                                                    @Override // X.InterfaceC1139990ff8
                                                    public final void onFail(String activityId) {
                                                        Intrinsics.checkNotNullParameter(activityId, "activityId");
                                                        FeedRedPacketManager.LIZIZ = 0L;
                                                    }
                                                });
                                            }
                                        }
                                        if (c1140990fgkArr4.length != 0) {
                                            FeedRedPacketManager.LIZ.getClass();
                                            Iterator it2 = ((ArrayList) FeedRedPacketManager.LJFF).iterator();
                                            while (it2.hasNext()) {
                                                InterfaceC1140980fgj interfaceC1140980fgj = (InterfaceC1140980fgj) ((SoftReference) it2.next()).get();
                                                if (interfaceC1140980fgj != null) {
                                                    interfaceC1140980fgj.LJ();
                                                }
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                        } else {
                            ((Keva) FeedRedPacketManager.LIZJ.getValue()).storeStringArray("keva_key_activity_list", (String[]) arrayList.toArray(new String[0]));
                            final C1140990fgk[] c1140990fgkArr5 = c1140990fgkArr;
                            FeedRedPacketManager.LIZIZ = System.currentTimeMillis();
                            Task.callInBackground(new Callable() { // from class: X.0fgh
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    ((LinkedHashMap) FeedRedPacketManager.LIZLLL).clear();
                                    for (C1140990fgk c1140990fgk3 : c1140990fgkArr5) {
                                        if (!TextUtils.isEmpty(c1140990fgk3.LIZ()) && !TextUtils.isEmpty(c1140990fgk3.LIZLLL()) && !TextUtils.isEmpty(c1140990fgk3.LJ())) {
                                            String strLIZ3 = c1140990fgk3.LIZ();
                                            Intrinsics.checkNotNull(strLIZ3);
                                            String strLJ = c1140990fgk3.LJ();
                                            Intrinsics.checkNotNull(strLJ);
                                            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(strLJ);
                                            String strLIZLLL = c1140990fgk3.LIZLLL();
                                            Intrinsics.checkNotNull(strLIZLLL);
                                            C1139970ff6 c1139970ff6 = new C1139970ff6(strLIZ3, arrayListArrayListOf, strLIZLLL, c1140990fgk3.LJIIIIZZ());
                                            Map<String, C1139970ff6> map2 = FeedRedPacketManager.LIZLLL;
                                            String strLIZ4 = c1140990fgk3.LIZ();
                                            Intrinsics.checkNotNull(strLIZ4);
                                            map2.put(strLIZ4, c1139970ff6);
                                            Context contextLIZ = C1891780zDh.LIZ();
                                            Intrinsics.checkNotNullExpressionValue(contextLIZ, "getContext(...)");
                                            c1139970ff6.LJIIIIZZ(contextLIZ, new InterfaceC1139990ff8() { // from class: X.0fgg
                                                @Override // X.InterfaceC1139990ff8
                                                public final void onSuccess(String activityId) {
                                                    Intrinsics.checkNotNullParameter(activityId, "activityId");
                                                }

                                                @Override // X.InterfaceC1139990ff8
                                                public final void onFail(String activityId) {
                                                    Intrinsics.checkNotNullParameter(activityId, "activityId");
                                                    FeedRedPacketManager.LIZIZ = 0L;
                                                }
                                            });
                                        }
                                    }
                                    if (c1140990fgkArr5.length != 0) {
                                        FeedRedPacketManager.LIZ.getClass();
                                        Iterator it2 = ((ArrayList) FeedRedPacketManager.LJFF).iterator();
                                        while (it2.hasNext()) {
                                            InterfaceC1140980fgj interfaceC1140980fgj = (InterfaceC1140980fgj) ((SoftReference) it2.next()).get();
                                            if (interfaceC1140980fgj != null) {
                                                interfaceC1140980fgj.LJ();
                                            }
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.int24.FeedRedPacketManager$onSettingChange$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final C1FOJ LJIIIIZZ(String activityId) {
        C1140990fgk[] activityVideoResource;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        FeedRedPacketManager.LIZ.getClass();
        if (TextUtils.isEmpty(activityId)) {
            return null;
        }
        if (FeedRedPacketManager.LIZLLL.isEmpty()) {
            String string = ((Keva) FeedRedPacketManager.LIZJ.getValue()).getString("keva_key_last_activity_data", "");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                if (!TextUtils.isEmpty(string) && (activityVideoResource = ((LastActivityVideoResource) C09E0.LIZ().fromJson(string, LastActivityVideoResource.class)).getActivityVideoResource()) != null) {
                    for (C1140990fgk c1140990fgk : activityVideoResource) {
                        if (C1149970fvE.LJFF(c1140990fgk.LIZ(), c1140990fgk.LIZLLL(), c1140990fgk.LIZLLL())) {
                            String strLIZ = c1140990fgk.LIZ();
                            Intrinsics.checkNotNull(strLIZ);
                            String strLJ = c1140990fgk.LJ();
                            Intrinsics.checkNotNull(strLJ);
                            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(strLJ);
                            String strLIZLLL = c1140990fgk.LIZLLL();
                            Intrinsics.checkNotNull(strLIZLLL);
                            C1139970ff6 c1139970ff6 = new C1139970ff6(strLIZ, arrayListArrayListOf, strLIZLLL, c1140990fgk.LJIIIIZZ());
                            String strLIZ2 = c1140990fgk.LIZ();
                            Intrinsics.checkNotNull(strLIZ2);
                            linkedHashMap.put(strLIZ2, c1139970ff6);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.int24.fee159", "locad", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (!linkedHashMap.isEmpty()) {
                FeedRedPacketManager.LIZLLL = linkedHashMap;
            }
        }
        return (C1FOJ) ((LinkedHashMap) FeedRedPacketManager.LIZLLL).get(activityId);
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final boolean LIZLLL(FragmentActivity fragmentActivity, Aweme aweme) {
        if (fragmentActivity != null && C0W45.LIZ() != null && C0W45.LIZLLL() && C0W45.LIZIZ(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.ISpecActService
    public final void LJIIJ(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            StringBuilder sb = new StringBuilder();
            if (!str.startsWith("https://") && !str.startsWith("http://")) {
                sb.append(str);
                C2249061Cth.LIZLLL();
                C2249061Cth.LJFF.LJIIIZ(sb.toString());
                return;
            }
            try {
                sb.append("aweme://ame/webview/");
                sb.append("?url=");
                sb.append(URLEncoder.encode(str, "ISO-8859-1"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fes.chr1.com299", "oppagwsc", "java/lang/Exception", ProfileManager.VERSION);
            }
            Intent intentLIZIZ = AbstractC1548420qHt.LIZIZ(Uri.parse(sb.toString()));
            intentLIZIZ.putExtra("hide_more", false);
            intentLIZIZ.putExtra("bundle_auto_play_audio", true);
            AppBaseUtils.LIZJ(context, intentLIZIZ);
        }
    }
}
