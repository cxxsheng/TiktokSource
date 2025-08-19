package kotlin.jvm.internal;

import X.C1758680vl1;
import X.C1BVM;
import X.C2196101AqT;
import X.C2210191BVm;
import X.C2317381Fgb;
import X.C853280XSp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.ies.logic.model.api.response.ProfileNaviUserConfigAcquirerResponse;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviViewModel;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.profile.MusicProfileExportService;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public class ALambdaS16S2300000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S2300000_46 aLambdaS16S2300000_46, Object obj) {
        String uid;
        C2196101AqT c2196101AqT = (C2196101AqT) obj;
        MusicProfileExportService musicProfileExportService = (MusicProfileExportService) aLambdaS16S2300000_46.l4;
        String str = aLambdaS16S2300000_46.s0;
        String str2 = aLambdaS16S2300000_46.s1;
        User user = (User) aLambdaS16S2300000_46.l3;
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        GuideUseLunaScene guideUseLunaScene = (GuideUseLunaScene) aLambdaS16S2300000_46.l2;
        musicProfileExportService.getClass();
        MusicProfileExportService.LIZJ(str, str2, uid, guideUseLunaScene, false, c2196101AqT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS16S2300000_46 aLambdaS16S2300000_46, Object obj) {
        String uid;
        C2196101AqT c2196101AqT = (C2196101AqT) obj;
        MusicProfileExportService musicProfileExportService = (MusicProfileExportService) aLambdaS16S2300000_46.l4;
        String str = aLambdaS16S2300000_46.s0;
        String str2 = aLambdaS16S2300000_46.s1;
        User user = (User) aLambdaS16S2300000_46.l3;
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        GuideUseLunaScene guideUseLunaScene = (GuideUseLunaScene) aLambdaS16S2300000_46.l2;
        musicProfileExportService.getClass();
        MusicProfileExportService.LIZJ(str, str2, uid, guideUseLunaScene, false, c2196101AqT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS16S2300000_46 aLambdaS16S2300000_46, Object obj) {
        C2210191BVm badgeVerifyResult = (C2210191BVm) obj;
        Intrinsics.checkNotNullParameter(badgeVerifyResult, "badgeVerifyResult");
        C853280XSp c853280XSp = (C853280XSp) aLambdaS16S2300000_46.l3;
        MPFBottomTabComponent mPFBottomTabComponent = (MPFBottomTabComponent) aLambdaS16S2300000_46.l4;
        BadgeTask badgeTask = badgeVerifyResult.LIZ;
        c853280XSp.LJ = C1BVM.LIZ(mPFBottomTabComponent, badgeTask.LIZ, badgeTask.LIZIZ, "BadgeText", aLambdaS16S2300000_46.s1, null);
        MPFBottomTabComponent mPFBottomTabComponent2 = (MPFBottomTabComponent) aLambdaS16S2300000_46.l4;
        BadgeTask badgeTask2 = badgeVerifyResult.LIZ;
        return Integer.valueOf(mPFBottomTabComponent2.LLIZ(badgeTask2.LIZ, aLambdaS16S2300000_46.s1, aLambdaS16S2300000_46.s0, badgeTask2.LIZIZ, (C853280XSp) aLambdaS16S2300000_46.l3, badgeVerifyResult.LIZIZ.LIZ, (C1758680vl1) aLambdaS16S2300000_46.l2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S2300000_46 aLambdaS16S2300000_46, Object obj) {
        List<ProfileNaviUserConfigureModel> listLJJLIIIJLJLI;
        Object next;
        int i;
        Effect effect;
        String sdkExtra;
        Object next2;
        boolean z;
        ProfileNaviState setState = (ProfileNaviState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        ProfileNaviUserConfigureModel profileNaviUserConfigureModelLJJLIIIJLLLLLLLZ = ((ProfileNaviUserConfigAcquirerResponse) aLambdaS16S2300000_46.l2).LJJLIIIJLLLLLLLZ();
        if (profileNaviUserConfigureModelLJJLIIIJLLLLLLLZ == null) {
            profileNaviUserConfigureModelLJJLIIIJLLLLLLLZ = new ProfileNaviUserConfigureModel(null, null, null, null);
        }
        if (StringsKt__StringsKt.isBlank(aLambdaS16S2300000_46.s0) && StringsKt__StringsKt.isBlank(aLambdaS16S2300000_46.s1)) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listLJJLIIIJLJLI = ((ProfileNaviUserConfigAcquirerResponse) aLambdaS16S2300000_46.l2).LJJLIIIJLJLI();
            ProfileNaviViewModel profileNaviViewModel = (ProfileNaviViewModel) aLambdaS16S2300000_46.l4;
            ProfileNaviUserConfigAcquirerResponse profileNaviUserConfigAcquirerResponse = (ProfileNaviUserConfigAcquirerResponse) aLambdaS16S2300000_46.l2;
            List list = (List) aLambdaS16S2300000_46.l3;
            List<ProfileNaviUserConfigureModel> listLJJLIIIJLJLI2 = profileNaviUserConfigAcquirerResponse.LJJLIIIJLJLI();
            profileNaviViewModel.getClass();
            if (listLJJLIIIJLJLI2 != null) {
                try {
                    for (ProfileNaviUserConfigureModel profileNaviUserConfigureModel : listLJJLIIIJLJLI2) {
                        String config = profileNaviUserConfigureModel.getConfig();
                        if (config == null || config.length() == 0) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(((UserStruct) next).getUid(), String.valueOf(profileNaviUserConfigureModel.getUid()))) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            UserStruct userStruct = (UserStruct) next;
                            if (userStruct != null && userStruct.getGender() == 1) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            List<? extends Effect> list2 = C2317381Fgb.LJIIIZ;
                            if (list2 != null) {
                                Iterator<T> it2 = list2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                        if (JSONObjectProtectorUtils.getInt(new JSONObject(((Effect) next2).getSdkExtra()), "gender") == i) {
                                            break;
                                        }
                                    } else {
                                        next2 = null;
                                        break;
                                    }
                                }
                                effect = (Effect) next2;
                            } else {
                                effect = null;
                            }
                            if (effect != null) {
                                sdkExtra = effect.getSdkExtra();
                            } else {
                                sdkExtra = null;
                            }
                            profileNaviUserConfigureModel.setConfig(JSONObjectProtectorUtils.getString(new JSONObject(sdkExtra), "avatar_data"));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.ui_.vie5.pro170", "adefdre", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (listLJJLIIIJLJLI == null) {
                listLJJLIIIJLJLI = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        ProfileNaviUserConfigureModel profileNaviUserConfigureModelLJJLIIIJLLLLLLLZ2 = ((ProfileNaviUserConfigAcquirerResponse) aLambdaS16S2300000_46.l2).LJJLIIIJLLLLLLLZ();
        if (profileNaviUserConfigureModelLJJLIIIJLLLLLLLZ2 != null && profileNaviUserConfigureModelLJJLIIIJLLLLLLLZ2.getAvatarId() != null) {
            z = false;
        } else {
            z = true;
        }
        return setState.copy(setState.users, profileNaviUserConfigureModelLJJLIIIJLLLLLLLZ, listLJJLIIIJLJLI, setState.autoSwitchAvatar, setState.isNightMode, z, setState.userStuffResponse, setState.fontEndSchema, setState.skipCreatedRedirection, setState.enterFrom, setState.applyKey);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S2300000_46(C853280XSp c853280XSp, MPFBottomTabComponent mPFBottomTabComponent, String str, String str2, C1758680vl1 c1758680vl1, int i) {
        super(1);
        this.$t = i;
        this.l3 = c853280XSp;
        this.l4 = mPFBottomTabComponent;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = c1758680vl1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S2300000_46(ProfileNaviUserConfigAcquirerResponse profileNaviUserConfigAcquirerResponse, ProfileNaviUserConfigAcquirerResponse profileNaviUserConfigAcquirerResponse2, String str, String str2, ProfileNaviViewModel profileNaviViewModel, List<UserStruct> list) {
        super(1);
        this.$t = list;
        this.l2 = profileNaviUserConfigAcquirerResponse;
        this.s0 = profileNaviUserConfigAcquirerResponse2;
        this.s1 = str;
        this.l4 = str2;
        this.l3 = profileNaviViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S2300000_46(MusicProfileExportService musicProfileExportService, String str, String str2, User user, GuideUseLunaScene guideUseLunaScene, int i) {
        super(1);
        this.$t = i;
        this.l4 = musicProfileExportService;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = user;
        this.l2 = guideUseLunaScene;
    }
}
