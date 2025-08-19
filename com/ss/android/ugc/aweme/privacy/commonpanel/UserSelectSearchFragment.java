package com.ss.android.ugc.aweme.privacy.commonpanel;

import X.C1DC1;
import X.C1DC4;
import X.C1DC6;
import X.C1DCB;
import X.C1DCS;
import X.C941150aUQ;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS135S0100000_48;
import Y.AObjectS183S0100000_48;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.interaction.api.mention.MentionService;
import com.ss.android.ugc.aweme.privacy.ListViewModel;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class UserSelectSearchFragment extends Fragment implements WeakHandler.IHandler, SceneInterface {
    public static final /* synthetic */ int k = 0;
    public Map<Integer, View> c = new LinkedHashMap();
    public C1DCB d;
    public C1DC4 e;
    public CommonPanelParams f;
    public final WeakHandler g;
    public String h;
    public final Lazy j;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/privacy/commonpanel/UserSelectSearchFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "UserSelectSearchFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final UserSelectAdapter uV() {
        return (UserSelectAdapter) this.j.getValue();
    }

    public UserSelectSearchFragment() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "UserSelectSearchFragment_<init>_mWeakHandler");
        this.g = weakHandler;
        this.j = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS833S0100000_2(this, 361));
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        C1DCB c1dcb;
        if (message != null && message.what == 0 && (c1dcb = this.d) != null) {
            c1dcb.search(this.h);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void vV(int i) {
        String bottomText;
        String strRelease;
        String bottomText2;
        if (getContext() != null && getContext() != null) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.ccd);
            CommonPanelParams commonPanelParams = this.f;
            boolean z = false;
            if (commonPanelParams != null && (bottomText2 = commonPanelParams.getBottomText()) != null && bottomText2.length() == 0) {
                z = true;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("完成（");
                sb.append(i);
                sb.append((char) 65289);
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                CommonPanelParams commonPanelParams2 = this.f;
                if (commonPanelParams2 != null) {
                    bottomText = commonPanelParams2.getBottomText();
                } else {
                    bottomText = null;
                }
                sb2.append(bottomText);
                sb2.append((char) 65288);
                sb2.append(i);
                sb2.append((char) 65289);
                strRelease = StringBuilderCache.release(sb2);
            }
            textView.setText(strRelease);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        C1DC4 c1dc4;
        int size;
        List<User> listDl1;
        NextLiveData nextLiveData;
        MutableLiveData<List<String>> mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        Fragment parentFragment;
        ViewModelProvider viewModelProviderOf;
        super.onActivityCreated(bundle);
        CommonPanelParams commonPanelParams = this.f;
        C1DCB c1dcb = null;
        if (commonPanelParams != null && (parentFragment = getParentFragment()) != null && (viewModelProviderOf = ViewModelProviders.of(parentFragment, new C1DC1(commonPanelParams))) != null) {
            c1dc4 = (C1DC4) viewModelProviderOf.get(C1DC4.class);
        } else {
            c1dc4 = null;
        }
        this.e = c1dc4;
        CommonPanelParams commonPanelParams2 = this.f;
        if (commonPanelParams2 != null) {
            c1dcb = (C1DCB) ViewModelProviders.of(this, new C1DC6(commonPanelParams2)).get(C1DCB.class);
        }
        this.d = c1dcb;
        C1DC4 c1dc42 = this.e;
        if (c1dc42 != null && (mutableLiveData2 = c1dc42.l) != null) {
            mutableLiveData2.observe(this, new AObjectS183S0100000_48(this, 68));
        }
        C1DC4 c1dc43 = this.e;
        if (c1dc43 != null && (mutableLiveData = c1dc43.k) != null) {
            mutableLiveData.observe(this, new AObjectS183S0100000_48(this, 69));
        }
        C1DC4 c1dc44 = this.e;
        if (c1dc44 != null && (nextLiveData = c1dc44.i) != null) {
            nextLiveData.observe(this, new AObjectS183S0100000_48(this, 70));
        }
        C1DC4 c1dc45 = this.e;
        if (c1dc45 != null && (listDl1 = c1dc45.dl1()) != null) {
            size = listDl1.size();
        } else {
            size = 0;
        }
        vV(size);
        C1DCB c1dcb2 = this.d;
        if (c1dcb2 != null) {
            ListViewModel.Zk1(c1dcb2, this, C1DCS.LIZ(new ALambdaS879S0100000_48(this, 424), new ALambdaS932S0100000_48(this, 342), new ALambdaS984S0100000_48(this, 69)), C1DCS.LIZ(new ALambdaS879S0100000_48(this, 425), new ALambdaS932S0100000_48(this, 343), new ALambdaS984S0100000_48(this, 70)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context context = getContext();
        if (context != null) {
            ((TextView) _$_findCachedViewById(R.id.ccd)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.tc9);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(uV());
        final Context context2 = recyclerView.getContext();
        recyclerView.addOnScrollListener(new C941150aUQ(context2) { // from class: X.1DCA
            @Override // X.C941150aUQ, androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                MutableLiveData<Unit> mutableLiveData;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, i);
                C1DC4 c1dc4 = this.b.e;
                if (c1dc4 != null && (mutableLiveData = c1dc4.n) != null) {
                    mutableLiveData.setValue(Unit.INSTANCE);
                }
            }
        });
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.xf__res_0x7f0a9969);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840ac, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3455));
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.LJFF("搜索结果为空");
        builder.LIZJ("没有搜索到相关内容");
        builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        uV().o = new InterfaceC1512505pI() { // from class: X.1DCC
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                C1DCB c1dcb = this.a.d;
                if (c1dcb != null) {
                    ((C1DCH) c1dcb.d.getValue()).LIZIZ.setValue(1);
                    c1dcb.k.add(MentionService.INSTANCE.LIZIZ(c1dcb.h.getNeedFilterBlackList(), c1dcb.e, c1dcb.j, c1dcb.h.getSearchPageSize()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(c1dcb, 335), 75), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(c1dcb, 336), 75)));
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ccd), new ACListenerS40S0100000_2(this, 3454));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1027, viewGroup, false);
    }
}
