package com.ss.android.ugc.aweme.familiar.service;

import X.AnonymousClass1190;
import X.C0W5X;
import X.C0W5Y;
import X.C192305105c;
import X.C19362110iG;
import X.C194957119c;
import X.C1DCZ;
import X.C20462514vM;
import X.C204900js;
import X.C21629519e6;
import X.C2331891G9o;
import X.C540060Kzx;
import X.C686502fM;
import X.C800102xg;
import X.C8306036f;
import X.C8307036g;
import X.InterfaceC1256900ihh;
import X.InterfaceC1678410tfY;
import X.InterfaceC19335410dx;
import X.InterfaceC19375910kU;
import X.InterfaceC19380410lD;
import X.InterfaceC686602fN;
import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.core.kit.service.BaseBridgeService;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.interceptor.IInterceptor;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.adapter.SocialAwemeTypeAdapterFactory;
import com.ss.android.ugc.aweme.familiar.adapter.SocialUserTypeAdapterFactory;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.familiar.launch.CircleEnvInfoLegoTask;
import com.ss.android.ugc.aweme.familiar.launch.FamiliarLaunchLegoTask;
import com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService;
import com.ss.android.ugc.aweme.familiar.snackbar.SnackbarQueueManager;
import com.ss.android.ugc.aweme.familiar.snackbar.SocialCommonSnackBarManager;
import com.ss.android.ugc.aweme.familiar.snackbar.SupportRevertSnackBar;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.FeedActionSheet;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FamiliarServiceImpl implements IFamiliarService {
    public static volatile FamiliarServiceImpl LIZ;

    public static FamiliarServiceImpl LJIJI() {
        if (LIZ == null) {
            synchronized (FamiliarServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final C0W5Y LJIIJ() {
        return new C0W5Y() { // from class: X.08CW
            @Override // X.C0W5Y
            public final Keva getStorage() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("familiar_user_setting_");
                sb.append(AccountProxyService.userService().getCurUserId());
                Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(repo, "<get-userRepo>(...)");
                return repo;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final InterfaceC1678410tfY LJIIJJI() {
        return SocialFamiliarSettingsManager.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final InterfaceC1256900ihh LJIILIIL() {
        return new InterfaceC1256900ihh() { // from class: X.035R
            @Override // X.InterfaceC1256900ihh
            public final List<LegoTask> createAppLaunchLegoTask() {
                ISocialCommonBusinessInnerService.LIZ.getClass();
                Set setLIZ = C800102xg.LIZ();
                ArrayList arrayList = new ArrayList();
                Iterator it = setLIZ.iterator();
                while (it.hasNext()) {
                    List<C035Q> listLJIIIZ = ((ISocialCommonBusinessInnerService) it.next()).LJIIIZ();
                    if (listLJIIIZ == null) {
                        listLJIIIZ = CollectionsKt__CollectionsKt.emptyList();
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList, listLJIIIZ);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    List<Pair<Integer, LegoTask>> listCreateAppLaunchLegoTask = ((C035Q) it2.next()).createAppLaunchLegoTask();
                    if (listCreateAppLaunchLegoTask == null) {
                        listCreateAppLaunchLegoTask = CollectionsKt__CollectionsKt.emptyList();
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listCreateAppLaunchLegoTask);
                }
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: X.02Bw
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Pair) t2).getFirst(), (Integer) ((Pair) t3).getFirst());
                    }
                });
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                Iterator it3 = listSortedWith.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((Pair) it3.next()).getSecond());
                }
                return arrayList3;
            }

            @Override // X.InterfaceC1256900ihh
            public final List<LegoTask> createAppLaunchBootFinishTask() {
                ISocialCommonBusinessInnerService.LIZ.getClass();
                Set setLIZ = C800102xg.LIZ();
                ArrayList arrayList = new ArrayList();
                Iterator it = setLIZ.iterator();
                while (it.hasNext()) {
                    List<C035Q> listLJIIIZ = ((ISocialCommonBusinessInnerService) it.next()).LJIIIZ();
                    if (listLJIIIZ == null) {
                        listLJIIIZ = CollectionsKt__CollectionsKt.emptyList();
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList, listLJIIIZ);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    List<Pair<Integer, LegoTask>> listCreateAppLaunchBootFinishTask = ((C035Q) it2.next()).createAppLaunchBootFinishTask();
                    if (listCreateAppLaunchBootFinishTask == null) {
                        listCreateAppLaunchBootFinishTask = CollectionsKt__CollectionsKt.emptyList();
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listCreateAppLaunchBootFinishTask);
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                mutableList.add(TuplesKt.to(8900, new FamiliarLaunchLegoTask()));
                mutableList.add(TuplesKt.to(10000, new CircleEnvInfoLegoTask()));
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(mutableList, new Comparator() { // from class: X.02Bv
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Pair) t2).getFirst(), (Integer) ((Pair) t3).getFirst());
                    }
                });
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                Iterator it3 = listSortedWith.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((Pair) it3.next()).getSecond());
                }
                return arrayList3;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final InterfaceC19335410dx LJIILL() {
        return SnackbarQueueManager.a;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final AnonymousClass1190 LJIILLIIL() {
        return SocialCommonSnackBarManager.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final Object getPushSettingCallback() {
        return new C0W5X() { // from class: X.036e
            @Override // X.C0W5X
            public final boolean S() {
                return false;
            }

            @Override // X.C0W5X
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ISocialCommonBusinessInnerService.LIZ.getClass();
                Iterator it = C800102xg.LIZ().iterator();
                while (it.hasNext()) {
                    ((ISocialCommonBusinessInnerService) it.next()).LJIIIIZZ(e);
                }
            }

            @Override // X.C0W5X
            public final void onSuccess(PushSettings settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                ISocialCommonBusinessInnerService.LIZ.getClass();
                Iterator it = C800102xg.LIZ().iterator();
                while (it.hasNext()) {
                    ((ISocialCommonBusinessInnerService) it.next()).LJIIJJI(settings);
                }
            }
        };
    }

    public static IFamiliarService LJIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarService.class, false);
        if (serviceFromMap != null) {
            return (IFamiliarService) serviceFromMap;
        }
        return LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final void LJIIIIZZ() {
        C194957119c.LIZ.getClass();
        ServiceCenter.Companion.instance().bind("familiar_feed", IBridgeService.class, new BaseBridgeService() { // from class: X.19Wc
            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                return CollectionsKt__CollectionsKt.mutableListOf(new C21593819Wb(providerFactory), new C21594019Wd(providerFactory));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final void LJIIL() {
        C8306036f c8306036f = C8307036g.LIZ;
        ArrayList<InterfaceC686602fN> arrayList = C686502fM.LIZ;
        if (!arrayList.contains(c8306036f)) {
            synchronized (arrayList) {
                arrayList.add(c8306036f);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final List<BaseComponent<ViewModel>> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        ISocialCommonBusinessInnerService.LIZ.getClass();
        Iterator it = C800102xg.LIZ().iterator();
        while (it.hasNext()) {
            List<BaseComponent<ViewModel>> listLIZIZ = ((ISocialCommonBusinessInnerService) it.next()).LIZIZ();
            if (listLIZIZ != null) {
                arrayList.addAll(listLIZIZ);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final List<BaseComponent<ViewModel>> LIZJ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(FamiliarTabService.INSTANCE.getSocialSceneService().getSocialSceneComponent());
        ISocialCommonBusinessInnerService.LIZ.getClass();
        Iterator it = C800102xg.LIZ().iterator();
        while (it.hasNext()) {
            List<BaseComponent<ViewModel>> listLIZJ = ((ISocialCommonBusinessInnerService) it.next()).LIZJ();
            if (listLIZJ != null) {
                arrayList.addAll(listLIZJ);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final List<BaseComponent<ViewModel>> LJ() {
        ArrayList arrayList = new ArrayList();
        ISocialCommonBusinessInnerService.LIZ.getClass();
        Iterator it = C800102xg.LIZ().iterator();
        while (it.hasNext()) {
            List<BaseComponent<ViewModel>> listLJ = ((ISocialCommonBusinessInnerService) it.next()).LJ();
            if (listLJ != null) {
                arrayList.addAll(listLJ);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final List<IInterceptor> LJFF() {
        ArrayList arrayList = new ArrayList();
        ISocialCommonBusinessInnerService.LIZ.getClass();
        Iterator it = C800102xg.LIZ().iterator();
        while (it.hasNext()) {
            ((ISocialCommonBusinessInnerService) it.next()).LJFF();
            arrayList.addAll(CollectionsKt__CollectionsKt.emptyList());
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final InterfaceC19375910kU LJII(C19362110iG c19362110iG) {
        return new SupportRevertSnackBar(c19362110iG);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final BottomSheetDialog LJIIZILJ(C540060Kzx builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        return new FeedActionSheet(builder);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final void preloadView(FragmentActivity fragmentActivity) {
        ISocialCommonBusinessInnerService.LIZ.getClass();
        Iterator it = C800102xg.LIZ().iterator();
        while (it.hasNext()) {
            ((ISocialCommonBusinessInnerService) it.next()).LJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final void LIZ(SocialFamiliarSettingData socialFamiliarSettingData) {
        SocialFamiliarSettingsManager socialFamiliarSettingsManager = SocialFamiliarSettingsManager.LIZ;
        if (socialFamiliarSettingData != null) {
            SocialFamiliarSettingsManager.LIZJ(socialFamiliarSettingData);
            ISocialCommonBusinessInnerService.LIZ.getClass();
            Iterator it = C800102xg.LIZ().iterator();
            while (it.hasNext()) {
                ((ISocialCommonBusinessInnerService) it.next()).LIZ(socialFamiliarSettingData);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final void LIZLLL(GsonBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (ABManager.getInstance().getBooleanValue(true, "social_field_aweme_opt", 31744, false)) {
            builder.registerTypeAdapterFactory(new SocialAwemeTypeAdapterFactory());
        }
        if (ABManager.getInstance().getBooleanValue(true, "social_field_user_opt", 31744, false)) {
            builder.registerTypeAdapterFactory(new SocialUserTypeAdapterFactory());
        }
        ISocialCommonBusinessInnerService.LIZ.getClass();
        Iterator it = C800102xg.LIZ().iterator();
        while (it.hasNext()) {
            ((ISocialCommonBusinessInnerService) it.next()).LIZLLL(builder);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final int[] LJIIIZ(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        C2331891G9o c2331891G9o = C2331891G9o.LIZ;
        c2331891G9o.getClass();
        return new int[]{C2331891G9o.LIZ(c2331891G9o, bitmap, new Rect(0, 0, bitmap.getWidth(), (int) (bitmap.getHeight() * 0.1f)), false, z, 4), C2331891G9o.LIZ(c2331891G9o, bitmap, new Rect(0, (int) (bitmap.getHeight() * 0.9f), bitmap.getWidth(), bitmap.getHeight()), false, z, 4)};
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final boolean LJI(Aweme aweme, String eventType) {
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Set<String> set = C192305105c.LIZ;
        String uid = null;
        if (ABManager.getInstance().getBooleanValue(true, "social_field_aweme_play_safety_check", 31744, false) && !C20462514vM.LIZ(aweme, null)) {
            return true;
        }
        if (ABManager.getInstance().getBooleanValue(true, "social_aweme_play_safety_check_enable", 31744, false) && (aid = aweme.getAid()) != null) {
            if (ABManager.getInstance().getBooleanValue(true, "social_aweme_play_safety_check_once", 31744, true) && C192305105c.LIZ.contains(aid)) {
                return false;
            }
            ABManager aBManager = ABManager.getInstance();
            List<String> list = C204900js.LIZ;
            List<String> list2 = (List) aBManager.getValueSafely(true, "social_aweme_play_safety_check_scene", 31744, List.class, list);
            if (list2 != null) {
                list = list2;
            }
            if (list.contains(eventType)) {
                C192305105c.LIZ.add(aid);
                return true;
            }
            if (ABManager.getInstance().getBooleanValue(true, "social_aweme_play_safety_check_mate", 31744, false)) {
                InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
                User author = aweme.getAuthor();
                if (author != null) {
                    uid = author.getUid();
                }
                if (interfaceC19380410lDLIZ.LIZIZ("safety_check", uid)) {
                    C192305105c.LIZ.add(aid);
                    return true;
                }
            }
            if (!ABManager.getInstance().getBooleanValue(true, "social_aweme_play_safety_check_story", 31744, false)) {
                return false;
            }
            if (!C21629519e6.LJJIL(aweme) && !C21629519e6.LJJJZ(aweme)) {
                return false;
            }
            C192305105c.LIZ.add(aid);
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarService
    public final int LJIILJJIL(Bitmap bitmap, Rect rect, boolean z) {
        Rect rect2 = rect;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        C2331891G9o c2331891G9o = C2331891G9o.LIZ;
        if (rect2 == null) {
            rect2 = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        }
        return C2331891G9o.LIZ(c2331891G9o, bitmap, rect2, z, false, 8);
    }
}
