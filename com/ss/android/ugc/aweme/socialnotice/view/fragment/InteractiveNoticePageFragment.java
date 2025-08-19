package com.ss.android.ugc.aweme.socialnotice.view.fragment;

import X.C205160159n;
import X.C2242021CiL;
import X.InterfaceC2241961CiF;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.btm.api.BtmSDK;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.socialnotice.quick.uimodule.NoticePageRootModule;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes44.dex */
public class InteractiveNoticePageFragment extends AmeBaseFragment implements QViewModelOwner {
    public long h;
    public final String c = "InteractiveNoticePageFragment";
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(870));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 554));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 555));
    public final QUIManager g = new QUIManager();
    public final C2242021CiL j = new InterfaceC2241961CiF() { // from class: X.1CiL
        @Override // X.InterfaceC2241961CiF
        public final void Uc1(Function1<? super Configuration, Unit> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (!((List) this.a.d.getValue()).contains(listener)) {
                ((List) this.a.d.getValue()).add(listener);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/socialnotice/view/fragment/InteractiveNoticePageFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "InteractiveNoticePageFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        ((List) this.d.getValue()).clear();
        super.onDestroyView();
        this.g.unbind(NoticePageRootModule.class);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.h;
        String source = this.c;
        Intrinsics.checkNotNullParameter(source, "source");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        eventMapBuilderNewBuilder.appendParam("source", source);
        eventMapBuilderNewBuilder.appendParam("is_high_fans", Boolean.valueOf(C205160159n.LIZLLL()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notice_page_stay_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "com.ss.android.ugc.aweme.socialnotice.utils.NotificationStatisticsKt", "logNoticePageStayDuration", "(JLjava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        this.h = System.currentTimeMillis();
        super.onCreate(bundle);
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b49619", (String) null);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Iterator it = ((List) this.d.getValue()).iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(newConfig);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:100:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0208  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r25, android.os.Bundle r26) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.view.fragment.InteractiveNoticePageFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.g;
        NoticePageRootModule noticePageRootModule = new NoticePageRootModule();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(noticePageRootModule, contextRequireContext, this, true);
        return this.g.rootView();
    }
}
