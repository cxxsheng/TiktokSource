package com.bytedance.ies.ui_for_d.viewModel;

import X.C2186801AbT;
import X.C2186831AbW;
import X.C2187341AcL;
import X.C2187421AcT;
import X.C2317381Fgb;
import Y.AConsumerS133S0100000_46;
import com.bytedance.ies.logic.model.api.request.ProfileNaviUserStuffListRequest;
import com.bytedance.ies.logic.model.api.response.ProfileNaviStuffDataModel;
import com.bytedance.ies.logic.model.api.response.ProfileNaviUserConfigAcquirerResponse;
import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS16S2300000_46;
import kotlin.jvm.internal.ALambdaS72S1300000_46;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class ProfileNaviViewModel extends BaseJediViewModel<ProfileNaviState> {
    public static final /* synthetic */ int b = 0;
    public final HashMap<String, HashSet<ProfileNaviStuffDataModel>> a = new HashMap<>();

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ProfileNaviState(CollectionsKt__CollectionsKt.emptyList(), null, null, null, false, false, null, null, false, null, null);
    }

    public final void cl1(Boolean bool, String str, List users, Boolean bool2) {
        final String strJoinToString$default;
        Intrinsics.checkNotNullParameter(users, "users");
        final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) users);
        if (mutableList.isEmpty()) {
            mutableList.add(new UserStruct());
        }
        if (C2186831AbW.LIZ()) {
            setState(AFLambdaS405S0000000_46.get$arr$(71));
        } else {
            ProfileNaviUserStuffListRequest.Api api = ProfileNaviUserStuffListRequest.LIZ;
            C2186801AbT.LIZ().subscribeOn(Schedulers.single()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46(this, 23), new AConsumerS133S0100000_46(new Function1<Throwable, Unit>() { // from class: com.bytedance.ies.ui_for_d.viewModel.ProfileNaviViewModel$requestUserConfig$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    String message;
                    Throwable th2 = th;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getUserStuffList: onFailed ");
                    if (th2 != null) {
                        message = th2.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    StringBuilderCache.release(sb);
                    return Unit.INSTANCE;
                }
            }, 22));
            List listDrop = CollectionsKt___CollectionsKt.drop(mutableList, 1);
            final String strJoinToString$default2 = "";
            if (!C2317381Fgb.LIZLLL) {
                strJoinToString$default = "";
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listDrop) {
                    if (!StringsKt__StringsKt.isBlank(((UserStruct) obj).getSecUid())) {
                        arrayList.add(obj);
                    }
                }
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS405S0000000_46.get$arr$(72), 30, null);
            }
            if (!C2317381Fgb.LIZLLL || StringsKt__StringsKt.isBlank(strJoinToString$default)) {
                strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(listDrop, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS401S0000000_42.get$arr$(13), 30, null);
            }
            C2187421AcT c2187421AcT = C2187341AcL.LIZIZ;
            C2187341AcL.LIZJ(((UserStruct) mutableList.get(0)).getUid(), strJoinToString$default2, strJoinToString$default).subscribeOn(Schedulers.single()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<ProfileNaviUserConfigAcquirerResponse>() { // from class: X.1AbQ
                @Override // io.reactivex.functions.Consumer
                public final void accept(ProfileNaviUserConfigAcquirerResponse profileNaviUserConfigAcquirerResponse) {
                    ProfileNaviUserConfigAcquirerResponse profileNaviUserConfigAcquirerResponse2 = profileNaviUserConfigAcquirerResponse;
                    if (profileNaviUserConfigAcquirerResponse2 != null) {
                        if (profileNaviUserConfigAcquirerResponse2.error_code == 0) {
                            ProfileNaviViewModel profileNaviViewModel = this.a;
                            profileNaviViewModel.setState(new ALambdaS16S2300000_46(profileNaviUserConfigAcquirerResponse2, (ProfileNaviUserConfigAcquirerResponse) strJoinToString$default, strJoinToString$default2, (String) profileNaviViewModel, (ProfileNaviViewModel) mutableList, (List<UserStruct>) 0));
                            return;
                        }
                        EventHelper.LJFF(1, "", "cant get the config of user by network", mutableList.get(0).getUid());
                        ProfileNaviViewModel profileNaviViewModel2 = this.a;
                        int i = profileNaviUserConfigAcquirerResponse2.error_code;
                        String str2 = profileNaviUserConfigAcquirerResponse2.status_msg;
                        profileNaviViewModel2.getClass();
                        if (i == 3002238) {
                            if (str2 == null) {
                                return;
                            }
                            C685560Qo3.LIZIZ(str2);
                            return;
                        }
                        C685560Qo3.LIZ();
                    }
                }
            }, new AConsumerS133S0100000_46((Function1) new ALambdaS926S0100000_42(this, 108), 22));
        }
        setStateImmediate(new ALambdaS72S1300000_46(bool2, (Boolean) str, (String) mutableList, (List<UserStruct>) bool, (Boolean) 0));
    }
}
