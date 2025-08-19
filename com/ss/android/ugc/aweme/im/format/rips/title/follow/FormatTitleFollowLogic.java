package com.ss.android.ugc.aweme.im.format.rips.title.follow;

import X.C1707860uR3;
import X.C1708630uSI;
import X.C1711350uWg;
import X.C21621519co;
import X.C2287708r2;
import X.C300850Bk0;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC21621619cp;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.formatapi.service.IFormatOuterService;
import com.bytedance.android.formatimpl.service.FormatOuterService;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class FormatTitleFollowLogic extends BasicRipsLogic<C1708630uSI> implements FormatTitleFollowApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty formatPlayServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final FormatPlayServiceLogic getFormatPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.formatPlayServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatTitleFollowLogic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.format.rips.title.follow.FormatTitleFollowApi
    public int getFollowStatus() {
        FollowStatusState followStatusState;
        C1711350uWg c1711350uWg;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        FormatPlayServiceLogic formatPlayServiceLogic = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtQl1 = c1711350uWg.ql1()) != null && interfaceC1162204ZtQl1.getValue().booleanValue()) {
            return FollowStatusState.UNKNOWN.getStatus();
        }
        C1708630uSI state = getState();
        if (state == null || (followStatusState = state.a) == null) {
            followStatusState = FollowStatusState.UNKNOWN;
        }
        return followStatusState.getStatus();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        MutableLiveData<C1707860uR3> mutableLiveData;
        super.onCreate();
        EventBusWrapper.register(this);
        FormatPlayServiceLogic formatPlayServiceLogic = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic != null && (mutableLiveData = formatPlayServiceLogic.f) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2287708r2(new ALambdaS918S0100000_34(this, 737)));
        }
    }

    public final void doFollow() {
        C1711350uWg c1711350uWg;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value;
        Owner owner;
        Long lValueOf;
        String str;
        String value2;
        C1711350uWg c1711350uWg2;
        InterfaceC1702306eo<String> interfaceC1702306eoGl1;
        String value3;
        C1711350uWg c1711350uWg3;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        C1711350uWg c1711350uWg4;
        InterfaceC1162704Zy<Map<String, String>> interfaceC1162704ZyDl1;
        Map<String, String> value4;
        FormatPlayServiceLogic formatPlayServiceLogic = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1162704ZyKl1 = c1711350uWg.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null && (owner = value.getOwner()) != null && (lValueOf = Long.valueOf(owner.getUserId())) != null) {
            IFormatOuterService iFormatOuterServiceLJIIIIZZ = FormatOuterService.LJIIIIZZ();
            C300850Bk0 c300850Bk0 = new C300850Bk0(lValueOf.toString(), 1);
            FormatPlayServiceLogic formatPlayServiceLogic2 = getFormatPlayServiceLogic();
            String str2 = "";
            if (formatPlayServiceLogic2 == null || (c1711350uWg4 = formatPlayServiceLogic2.e) == null || (interfaceC1162704ZyDl1 = c1711350uWg4.dl1()) == null || (value4 = interfaceC1162704ZyDl1.getValue()) == null || (str = value4.get("session_id")) == null) {
                str = "";
            }
            FormatPlayServiceLogic formatPlayServiceLogic3 = getFormatPlayServiceLogic();
            if (formatPlayServiceLogic3 == null || (c1711350uWg3 = formatPlayServiceLogic3.e) == null || (interfaceC1702306eoFl1 = c1711350uWg3.fl1()) == null || (value2 = interfaceC1702306eoFl1.getValue()) == null) {
                value2 = "";
            }
            FormatPlayServiceLogic formatPlayServiceLogic4 = getFormatPlayServiceLogic();
            if (formatPlayServiceLogic4 != null && (c1711350uWg2 = formatPlayServiceLogic4.e) != null && (interfaceC1702306eoGl1 = c1711350uWg2.gl1()) != null && (value3 = interfaceC1702306eoGl1.getValue()) != null) {
                str2 = value3;
            }
            C21621519co c21621519co = new C21621519co("format", "top_button", str, value2, str2);
            if (!NetworkUtils.LJ((Context) getInjectionAware().get(Context.class, null))) {
                ToastUtil.centerToast("网络错误");
            } else if (iFormatOuterServiceLJIIIIZZ != null) {
                iFormatOuterServiceLJIIIIZZ.LIZ(c21621519co, c300850Bk0, new InterfaceC21621619cp() { // from class: X.0uSJ
                    @Override // X.InterfaceC21621619cp
                    public final void LIZLLL() {
                    }

                    @Override // X.InterfaceC21621619cp
                    public final void LIZ() {
                        this.LIZ.setState(AFLambdaS392S0000000_34.get$arr$(218));
                        ToastUtil.centerToast(R.string.__res_0x7f1132e9);
                    }

                    @Override // X.InterfaceC21621619cp
                    public final void LIZJ() {
                        this.LIZ.setState(AFLambdaS392S0000000_34.get$arr$(217));
                        ToastUtil.centerToast(R.string.__res_0x7f1132e8);
                    }

                    @Override // X.InterfaceC21621619cp
                    public final void LIZIZ(Exception e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // X.InterfaceC21621619cp
                    public final void onFollowFail(Exception e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1132e7);
                        if (e instanceof ApiServerException) {
                            String errorMsg = ((ApiServerException) e).getErrorMsg();
                            if (StringExtKt.isNotNullOrEmpty(errorMsg)) {
                                strLJFF = errorMsg;
                            }
                        }
                        ToastUtil.centerToast(strLJFF);
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatTitleFollowLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.formatPlayServiceLogic$delegate = getInjectionAware().LJI(this, FormatPlayServiceLogic.class, null);
    }

    @Subscribe
    public final void onFollowEvent(FollowStatus followStatus) {
        String userId;
        String string;
        FollowStatusState followStatusState;
        FollowStatusState followStatusState2;
        C1711350uWg c1711350uWg;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value;
        Owner owner;
        C1711350uWg c1711350uWg2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        FormatPlayServiceLogic formatPlayServiceLogic = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic != null && (c1711350uWg2 = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtQl1 = c1711350uWg2.ql1()) != null && interfaceC1162204ZtQl1.getValue().booleanValue()) {
            return;
        }
        FollowStatusState followStatusState3 = null;
        if (followStatus != null) {
            userId = followStatus.getUserId();
        } else {
            userId = null;
        }
        FormatPlayServiceLogic formatPlayServiceLogic2 = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic2 != null && (c1711350uWg = formatPlayServiceLogic2.e) != null && (interfaceC1162704ZyKl1 = c1711350uWg.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null && (owner = value.getOwner()) != null) {
            string = Long.valueOf(owner.getUserId()).toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(userId, string) && followStatus != null) {
            if (followStatus.getFollowStatus() == 0) {
                C1708630uSI state = getState();
                if (state != null) {
                    followStatusState2 = state.a;
                } else {
                    followStatusState2 = null;
                }
                if (followStatusState2 == FollowStatusState.FOLLOWED) {
                    setState(AFLambdaS392S0000000_34.get$arr$(223));
                }
                if (followStatus == null) {
                    return;
                }
            }
            if (followStatus.getFollowStatus() == 1 || followStatus.getFollowStatus() == 2) {
                C1708630uSI state2 = getState();
                if (state2 != null) {
                    followStatusState = state2.a;
                } else {
                    followStatusState = null;
                }
                if (followStatusState == FollowStatusState.UNFOLLOWED) {
                    setState(AFLambdaS392S0000000_34.get$arr$(224));
                }
                if (followStatus == null) {
                    return;
                }
            }
            if (followStatus.getFollowStatus() == 4) {
                C1708630uSI state3 = getState();
                if (state3 != null) {
                    followStatusState3 = state3.a;
                }
                if (followStatusState3 == FollowStatusState.UNFOLLOWED) {
                    setState(AFLambdaS392S0000000_34.get$arr$(225));
                }
            }
        }
    }
}
