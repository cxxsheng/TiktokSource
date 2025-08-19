package com.ss.android.ugc.aweme.forward.editdialog.quick;

import X.C1656140t5d;
import X.C2238421CcX;
import X.C2238431CcY;
import X.C2238451Cca;
import X.C2238531Cci;
import X.C2238541Ccj;
import X.C2279008pd;
import X.C509410Jrc;
import X.InterfaceC19451810wj;
import X.InterfaceC2238521Cch;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.forward.editdialog.quick.QuickShareAtPresenter;
import com.ss.android.ugc.aweme.forward.editdialog.quick.common.ContentState;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.interaction.api.mention.MentionService;
import com.ss.android.ugc.aweme.interaction.api.mention.userlist.AtFriendDataStrategy;
import com.ss.android.ugc.aweme.interaction.api.mention.userlist.AtFriendType;
import com.ss.android.ugc.aweme.interaction.api.mention.userlist.AtListType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class QuickShareAtPresenter extends C2238531Cci {
    public View g;
    public ViewGroup h;
    public View i;
    public InterfaceC2238521Cch j;
    public long k;
    public ValueAnimator l = new ValueAnimator();

    /* renamed from: m, reason: collision with root package name */
    public final long f10251m = 300;

    @Override // X.C2238531Cci
    public final void unBind() {
        this.l.cancel();
    }

    public final void U() {
        List<User> allUsers;
        C2238431CcY c2238431CcY;
        InterfaceC2238521Cch interfaceC2238521Cch = this.j;
        if (interfaceC2238521Cch != null && (allUsers = interfaceC2238521Cch.getAllUsers()) != null && allUsers.isEmpty() && (c2238431CcY = this.f) != null) {
            c2238431CcY.Yk1(new C2238451Cca());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1Ccd] */
    @Override // X.C2238531Cci
    public final void initView(View rootView) {
        ViewGroup viewGroup;
        final Context context;
        View view;
        Function0<? extends List<String>> function0;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.a59);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.a57);
        List<String> listInvoke = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            viewGroup = null;
        }
        this.h = viewGroup;
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            InterfaceC2238521Cch interfaceC2238521CchLJ = MentionService.INSTANCE.LJ(context, new C2238541Ccj(AtFriendType.DEFAULT, AtFriendDataStrategy.FORWARD, UserActiveFetchScene.COMMENT_MENTION_LIST));
            this.j = interfaceC2238521CchLJ;
            if (interfaceC2238521CchLJ != null) {
                C2238431CcY c2238431CcY = this.f;
                if (c2238431CcY != null && (function0 = c2238431CcY.i) != null) {
                    listInvoke = function0.invoke();
                }
                interfaceC2238521CchLJ.LJ(listInvoke);
            }
            InterfaceC2238521Cch interfaceC2238521Cch = this.j;
            if (interfaceC2238521Cch != 0) {
                interfaceC2238521Cch.LIZJ(new InterfaceC19451810wj() { // from class: X.1Ccd
                    @Override // X.InterfaceC19451810wj
                    public final void LIZIZ(final User user) {
                        MutableLiveData<AbstractC2238501Ccf> mutableLiveData;
                        C2238431CcY c2238431CcY2 = this.LIZ.f;
                        if (c2238431CcY2 != null && (mutableLiveData = c2238431CcY2.k) != null) {
                            mutableLiveData.postValue(new AbstractC2238501Ccf(user) { // from class: X.1Cce
                            });
                        }
                        this.LIZ.U();
                    }

                    @Override // X.InterfaceC19451810wj
                    public final boolean LIZ(int i, final User user) {
                        AtListType listType;
                        Fragment fragment;
                        C2238431CcY c2238431CcY2;
                        MutableLiveData<AbstractC2238501Ccf> mutableLiveData;
                        Function1<? super User, Boolean> function1;
                        C2238431CcY c2238431CcY3 = this.LIZ.f;
                        if (c2238431CcY3 != null && (function1 = c2238431CcY3.h) != null && !function1.invoke(user).booleanValue()) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            QuickShareAtPresenter quickShareAtPresenter = this.LIZ;
                            if (jCurrentTimeMillis - quickShareAtPresenter.k > 2000) {
                                quickShareAtPresenter.k = System.currentTimeMillis();
                                Context context2 = context;
                                DmtToast.makeNegativeToast(context2, context2.getString(R.string.__res_0x7f111c38)).show();
                            }
                            return false;
                        }
                        C2238431CcY c2238431CcY4 = this.LIZ.f;
                        if (c2238431CcY4 != null && (mutableLiveData = c2238431CcY4.k) != null) {
                            mutableLiveData.postValue(new AbstractC2238501Ccf(user) { // from class: X.1Ccg
                            });
                        }
                        InterfaceC2238521Cch interfaceC2238521Cch2 = this.LIZ.j;
                        Context context3 = null;
                        if (interfaceC2238521Cch2 != null) {
                            listType = interfaceC2238521Cch2.getListType();
                        } else {
                            listType = null;
                        }
                        if (listType == AtListType.SEARCH && (c2238431CcY2 = this.LIZ.f) != null) {
                            c2238431CcY2.Yk1(new C2238451Cca());
                        }
                        QuickShareAtPresenter quickShareAtPresenter2 = this.LIZ;
                        quickShareAtPresenter2.getClass();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        String uid = user.getUid();
                        if (uid == null) {
                            uid = "";
                        }
                        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                        eventMapBuilderNewBuilder.appendParam("rank", i + 1);
                        eventMapBuilderNewBuilder.appendParam("relation_tag", Integer.valueOf(user.getFollowStatus()));
                        C1656140t5d c1656140t5d = quickShareAtPresenter2.c;
                        if (c1656140t5d != null && (fragment = c1656140t5d.a) != null) {
                            context3 = fragment.getContext();
                        }
                        C1070960drn c1070960drnLIZ = C1070970dro.LIZ(context3);
                        if (c1070960drnLIZ != null) {
                            eventMapBuilderNewBuilder.appendParam(c1070960drnLIZ.a);
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_add_at", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.forward.editdialog.quick.QuickShareAtPresenter", "com.ss.android.ugc.aweme.forward.editdialog.quick.QuickShareAtPresenter", "mobAddAtClick", "(Lcom/ss/android/ugc/aweme/profile/model/User;I)V", "0");
                        return true;
                    }
                });
            }
            InterfaceC2238521Cch interfaceC2238521Cch2 = this.j;
            if (interfaceC2238521Cch2 != null) {
                interfaceC2238521Cch2.LIZLLL(new ALambdaS932S0100000_48(this, 135));
            }
            InterfaceC2238521Cch interfaceC2238521Cch3 = this.j;
            if (interfaceC2238521Cch3 != null && (view = interfaceC2238521Cch3.getView()) != null) {
                ViewGroup viewGroup2 = this.h;
                if (viewGroup2 != null) {
                    viewGroup2.addView(view, -1, -2);
                }
                this.i = view;
            }
        }
    }

    @Override // X.C2238531Cci
    public final void observeVM(Fragment fragment) {
        MutableLiveData<ContentState> mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        MutableLiveData<List<String>> mutableLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C2238431CcY c2238431CcY = this.f;
        if (c2238431CcY != null && (mutableLiveData3 = c2238431CcY.l) != null) {
            mutableLiveData3.observe(fragment, new C2279008pd(new ALambdaS932S0100000_48(this, 136)));
        }
        C2238431CcY c2238431CcY2 = this.f;
        if (c2238431CcY2 != null && (mutableLiveData2 = c2238431CcY2.f4645m) != null) {
            mutableLiveData2.observe(fragment, new C2279008pd(new ALambdaS932S0100000_48(this, 137)));
        }
        C2238431CcY c2238431CcY3 = this.f;
        if (c2238431CcY3 != null && (mutableLiveData = c2238431CcY3.e) != null) {
            mutableLiveData.observe(fragment, new C2279008pd(new ALambdaS932S0100000_48(this, 138)));
        }
    }

    @Override // X.C2238531Cci, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        C1656140t5d c1656140t5d;
        Fragment fragment;
        super.mustBind(qModel, qUIManager);
        if (qModel instanceof C1656140t5d) {
            c1656140t5d = (C1656140t5d) qModel;
        } else {
            c1656140t5d = null;
        }
        if (C2238421CcX.LIZ(c1656140t5d) && c1656140t5d != null && (fragment = c1656140t5d.a) != null) {
            C2238431CcY c2238431CcY = (C2238431CcY) ViewModelProviders.of(fragment).get(C2238431CcY.class);
            this.f = c2238431CcY;
            if (c2238431CcY != null) {
                c2238431CcY.n.observe(fragment, new C509410Jrc(new ALambdaS520S0200000_48(c1656140t5d, this, 39)));
            }
        }
    }
}
