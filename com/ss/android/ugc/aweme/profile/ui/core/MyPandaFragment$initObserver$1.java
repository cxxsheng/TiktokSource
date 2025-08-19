package com.ss.android.ugc.aweme.profile.ui.core;

import X.C0XYZ;
import X.C10TZ;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.NewUserCount;
import com.ss.android.ugc.aweme.viewmodel.Resource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final /* synthetic */ class MyPandaFragment$initObserver$1 extends FunctionReferenceImpl implements Function1<Resource<NewUserCount>, Unit> {
    public MyPandaFragment$initObserver$1(Object obj) {
        super(1, obj, MyPandaFragment.class, "newUserCountChanged", "newUserCountChanged(Lcom/ss/android/ugc/aweme/viewmodel/Resource;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Resource<NewUserCount> resource) {
        invoke2(resource);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Resource<NewUserCount> resource) {
        C0XYZ c0xyz;
        C0XYZ c0xyz2;
        MyPandaFragment myPandaFragment = (MyPandaFragment) this.receiver;
        myPandaFragment.getClass();
        if (resource != null && resource.LIZIZ != null && resource.LIZ == Resource.Status.SUCCESS) {
            NewUserCount newUserCount = resource.LIZIZ;
            Intrinsics.checkNotNull(newUserCount);
            int count = newUserCount.getCount();
            NewUserCount newUserCount2 = resource.LIZIZ;
            Intrinsics.checkNotNull(newUserCount2);
            String users = newUserCount2.getUsersJsonString();
            if (count <= 0) {
                C10TZ c10tz = myPandaFragment.f;
                if (c10tz != null && (c0xyz2 = (C0XYZ) c10tz.LIZLLL(C0XYZ.class)) != null) {
                    c0xyz2.LJJZZIII(0);
                    return;
                }
                return;
            }
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("tip_show");
            mobClickObtain.setLabelName("recommend_friends");
            MobClickHelper.onEvent(mobClickObtain);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("action_type", "show");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("add_friends_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment", "com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment", "newUserCountChanged", "(Lcom/ss/android/ugc/aweme/viewmodel/Resource;)V", "0");
            FragmentActivity activity = myPandaFragment.getActivity();
            if (activity != null && myPandaFragment.z.isMainPage(myPandaFragment.getActivity()) && activity.getIntent().getBooleanExtra("is_have_intents", false)) {
                return;
            }
            C10TZ c10tz2 = myPandaFragment.f;
            if (c10tz2 != null && (c0xyz = (C0XYZ) c10tz2.LIZLLL(C0XYZ.class)) != null) {
                c0xyz.LJJZZIII(count);
            }
            C10TZ c10tz3 = myPandaFragment.f;
            if (c10tz3 == null) {
                return;
            }
            Intrinsics.checkNotNull(users);
            Intrinsics.checkNotNullParameter(users, "users");
            C0XYZ c0xyz3 = (C0XYZ) c10tz3.LIZLLL(C0XYZ.class);
            if (c0xyz3 == null) {
                return;
            }
            c0xyz3.f2443m = users;
        }
    }
}
