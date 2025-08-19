package com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.portrait;

import X.C1002310c54;
import X.C1007550cDW;
import X.C1361870lR0;
import X.C1361880lR1;
import X.C1IJS;
import X.C1IJU;
import X.C1IJV;
import X.C1IJW;
import X.C1IJX;
import X.C1IJY;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.portrait.DiamondUserPortraitRepository;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.portrait.DiamondUserPortraitViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class DiamondUserPortraitViewModel extends ViewModel {
    public static final /* synthetic */ int o = 0;
    public long a;
    public long b;
    public boolean c;
    public boolean d;
    public C1361870lR0 g;
    public C1IJS h;
    public C1IJW i;
    public C1007550cDW j;
    public List<C1IJY> k;
    public C1IJV l;
    public final C1IJU n;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(321));
    public DiamondUserPortraitRepository f = new DiamondUserPortraitRepository(AccountProxyService.userService().getCurUserId());

    /* renamed from: m, reason: collision with root package name */
    public final DiamondUserPortraitStrategy f8762m = new DiamondUserPortraitStrategy();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        AccountProxyService.userService().removeUserChangeListener(this.n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1IJU, com.ss.android.ugc.aweme.account.service.IAccountUserService$IAccountUserChangeListener] */
    public DiamondUserPortraitViewModel() {
        ?? r1 = new IAccountUserService.IAccountUserChangeListener() { // from class: X.1IJU
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "DiamondUserPortraitViewModel";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                String uid;
                DiamondUserPortraitViewModel diamondUserPortraitViewModel = this.a;
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                diamondUserPortraitViewModel.dl1();
                diamondUserPortraitViewModel.f = new DiamondUserPortraitRepository(uid);
                diamondUserPortraitViewModel.g = null;
                diamondUserPortraitViewModel.h = null;
                diamondUserPortraitViewModel.i = null;
                diamondUserPortraitViewModel.l = null;
                diamondUserPortraitViewModel.j = null;
                diamondUserPortraitViewModel.k = null;
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                DiamondUserPortraitViewModel diamondUserPortraitViewModel = this.a;
                String uid = newUser.getUid();
                diamondUserPortraitViewModel.dl1();
                diamondUserPortraitViewModel.f = new DiamondUserPortraitRepository(uid);
                diamondUserPortraitViewModel.g = null;
                diamondUserPortraitViewModel.h = null;
                diamondUserPortraitViewModel.i = null;
                diamondUserPortraitViewModel.l = null;
                diamondUserPortraitViewModel.j = null;
                diamondUserPortraitViewModel.k = null;
            }
        };
        this.n = r1;
        AccountProxyService.userService().addUserChangeListener(r1);
    }

    public final C1IJS Yk1() {
        C1IJS c1ijs;
        if (this.h == null) {
            String string = this.f.LIZIZ().getString("key_diamond_nearby_params", "");
            if (!TextUtils.isEmpty(string)) {
                try {
                    Object objFromJson = GsonUtil.fromJson(string, (Class<Object>) C1IJS.class);
                    Intrinsics.checkNotNull(objFromJson);
                    c1ijs = (C1IJS) objFromJson;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.sky.por.dia7", "gdia1neap", "java/lang/Exception", ProfileManager.VERSION);
                    c1ijs = new C1IJS();
                }
            } else {
                c1ijs = new C1IJS();
            }
            this.h = c1ijs;
        }
        return this.h;
    }

    public final C1IJW al1() {
        C1IJW c1ijw;
        if (this.i == null) {
            String string = this.f.LIZIZ().getString("key_diamond_skylight_params", "");
            if (!TextUtils.isEmpty(string)) {
                try {
                    Object objFromJson = GsonUtil.fromJson(string, (Class<Object>) C1IJW.class);
                    Intrinsics.checkNotNull(objFromJson);
                    c1ijw = (C1IJW) objFromJson;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.sky.por.dia7", "gdia1sky1p", "java/lang/Exception", ProfileManager.VERSION);
                    c1ijw = new C1IJW();
                }
            } else {
                c1ijw = new C1IJW();
            }
            this.i = c1ijw;
        }
        return this.i;
    }

    public final C1007550cDW bl1() {
        C1007550cDW c1007550cDW;
        if (this.j == null) {
            String string = this.f.LIZIZ().getString("key_diamond_life_video_params", "");
            if (!TextUtils.isEmpty(string)) {
                try {
                    Object objFromJson = GsonUtil.fromJson(string, (Class<Object>) C1007550cDW.class);
                    Intrinsics.checkNotNull(objFromJson);
                    c1007550cDW = (C1007550cDW) objFromJson;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.sky.por.dia7", "gdia1lifvip", "java/lang/Exception", ProfileManager.VERSION);
                    c1007550cDW = new C1007550cDW();
                }
            } else {
                c1007550cDW = new C1007550cDW();
            }
            this.j = c1007550cDW;
        }
        return this.j;
    }

    public final List<C1IJY> Zk1() {
        Iterable arrayList;
        List<C1IJY> mutableList;
        boolean z;
        if (this.k == null) {
            String string = this.f.LIZIZ().getString("key_diamond_user_operation_params", "");
            if (!TextUtils.isEmpty(string)) {
                try {
                    Object objFromJson = GsonUtil.fromJson(string, new TypeToken<List<C1IJY>>() { // from class: X.1005
                    }.getType());
                    Intrinsics.checkNotNull(objFromJson);
                    arrayList = (List) objFromJson;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.sky.por.dia7", "gdia1usbizope1li", "java/lang/Exception", ProfileManager.VERSION);
                    arrayList = new ArrayList();
                }
            } else {
                arrayList = new ArrayList();
            }
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (System.currentTimeMillis() - ((C1IJY) obj).LIZ < ((C1IJX) this.e.getValue()).LIZ().getOperationIntervalThresh() * 86400000) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        arrayList2.add(obj);
                    }
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            } else {
                mutableList = null;
            }
            this.k = mutableList;
        }
        return this.k;
    }

    public final void dl1() {
        cl1("leave");
        if (this.g == null) {
            this.g = this.f.LIZ();
        }
        C1361870lR0 c1361870lR0 = this.g;
        if (c1361870lR0 != null) {
            DiamondUserPortraitRepository diamondUserPortraitRepository = this.f;
            diamondUserPortraitRepository.getClass();
            diamondUserPortraitRepository.LIZIZ().storeString("key_diamond_portrait_params", GsonUtil.toJson(c1361870lR0));
        }
        C1IJS c1ijsYk1 = Yk1();
        if (c1ijsYk1 != null) {
            DiamondUserPortraitRepository diamondUserPortraitRepository2 = this.f;
            diamondUserPortraitRepository2.getClass();
            diamondUserPortraitRepository2.LIZIZ().storeString("key_diamond_nearby_params", GsonUtil.toJson(c1ijsYk1));
        }
        C1IJW c1ijwAl1 = al1();
        if (c1ijwAl1 != null) {
            DiamondUserPortraitRepository diamondUserPortraitRepository3 = this.f;
            diamondUserPortraitRepository3.getClass();
            diamondUserPortraitRepository3.LIZIZ().storeString("key_diamond_skylight_params", GsonUtil.toJson(c1ijwAl1));
        }
        C1007550cDW c1007550cDWBl1 = bl1();
        if (c1007550cDWBl1 != null) {
            DiamondUserPortraitRepository diamondUserPortraitRepository4 = this.f;
            diamondUserPortraitRepository4.getClass();
            diamondUserPortraitRepository4.LIZIZ().storeString("key_diamond_life_video_params", GsonUtil.toJson(c1007550cDWBl1));
        }
        List<C1IJY> listZk1 = Zk1();
        if (listZk1 != null) {
            DiamondUserPortraitRepository diamondUserPortraitRepository5 = this.f;
            diamondUserPortraitRepository5.getClass();
            diamondUserPortraitRepository5.LIZIZ().storeString("key_diamond_user_operation_params", GsonUtil.toJson(listZk1));
        }
    }

    public final void cl1(String enterMethod) {
        C1361870lR0 c1361870lR0;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        HashMap map = new HashMap();
        map.put("enter_method", enterMethod);
        map.put("user_id", AccountProxyService.userService().getCurUserId());
        map.put("device_id", DeviceRegisterManager.getDeviceId());
        if (Intrinsics.areEqual(enterMethod, "enter")) {
            if (this.g == null) {
                this.g = this.f.LIZ();
            }
            c1361870lR0 = this.g;
            if (c1361870lR0 == null) {
                c1361870lR0 = this.f.LIZ();
            }
        } else {
            ALambdaS936S0100000_52 aLambdaS936S0100000_52 = new ALambdaS936S0100000_52(this, 115);
            C1361880lR1 c1361880lR1 = new C1361880lR1();
            aLambdaS936S0100000_52.invoke(c1361880lR1);
            c1361870lR0 = new C1361870lR0(c1361880lR1);
            this.g = c1361870lR0;
        }
        map.put("diamond_perception_level", String.valueOf(c1361870lR0.LIZIZ));
        map.put("user_attribute", String.valueOf(c1361870lR0.LIZ));
        map.put("biz_attribute", c1361870lR0.LIZJ);
        C1IJS c1ijsYk1 = Yk1();
        if (c1ijsYk1 != null) {
            map.put("nearby_stay_time", String.valueOf(c1ijsYk1.LIZ));
        }
        C1IJW c1ijwAl1 = al1();
        if (c1ijwAl1 != null) {
            map.put("skylight_stay_time", String.valueOf(c1ijwAl1.LIZ));
            map.put("skylight_first_click_interval", String.valueOf(c1ijwAl1.LIZIZ));
            map.put("skylight_click_times", String.valueOf(c1ijwAl1.LIZJ));
            map.put("skylight_scroll_times", String.valueOf(c1ijwAl1.LIZLLL));
            map.put("capsule_click_times", String.valueOf(c1ijwAl1.LJI));
            map.put("diamond_user_depth", String.valueOf(c1ijwAl1.LJII));
            map.put("skylight_retention_interval", String.valueOf(c1ijwAl1.LJFF));
        }
        C1007550cDW c1007550cDWBl1 = bl1();
        if (c1007550cDWBl1 != null) {
            map.put("click_anchor_times", String.valueOf(c1007550cDWBl1.LIZ));
            map.put("click_anchor_ids", c1007550cDWBl1.LIZIZ.toString());
            map.put("life_service_video_count", String.valueOf(c1007550cDWBl1.LIZJ));
            map.put("life_service_video_ids", c1007550cDWBl1.LIZLLL.toString());
            map.put("life_service_video_operation_count", String.valueOf(c1007550cDWBl1.LJ));
        }
        C1002310c54.LIZJ("diamond_user_portrait", map);
    }
}
