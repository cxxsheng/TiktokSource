package com.ss.android.ugc.aweme.im.business.sharemergepage;

import X.C01G4;
import X.C1710760uVj;
import X.C2279871E5m;
import X.C576790Md0;
import X.C577270Mdm;
import X.InterfaceC1017920cUF;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPunishFoldSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ShareMergeFragment extends AmeBaseFragment implements InterfaceC1017920cUF {
    public static final /* synthetic */ int n = 0;
    public RecyclerView c;
    public DmtStatusView d;
    public Message j;
    public ShareMergeOpenPath k;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 722));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 723));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(442));
    public final MutableLiveData<Integer> h = new MutableLiveData<>(-1);
    public final C2279871E5m l = new C2279871E5m();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10555m = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 721));

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/sharemergepage/ShareMergeFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ShareMergeFragment";
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return wV().d;
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        wV().loadMore();
    }

    public final AdapterController<Message> uV() {
        return (AdapterController) this.f10555m.getValue();
    }

    public final ShareMergeSession vV() {
        return (ShareMergeSession) this.e.getValue();
    }

    public final ShareMergeViewModel wV() {
        return (ShareMergeViewModel) this.f.getValue();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C1710760uVj.LIZ(getContext()).LIZLLL(vV().getConversationId(), "ShareMergeFragment");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1710760uVj.LIZ(getContext()).LIZJ(vV().getConversationId());
        AwemePreloadHandler awemePreloadHandler = (AwemePreloadHandler) this.g.getValue();
        if (awemePreloadHandler != null) {
            awemePreloadHandler.destroy();
        }
        Context context = getContext();
        if (IMMsgPunishFoldSetting.LIZ() && context != null) {
            IMLog iMLog = IMLog.LIZ;
            WeakHashMap<Context, Map<String, Set<String>>> weakHashMap = C577270Mdm.LIZ;
            Intrinsics.checkNotNullParameter(weakHashMap, "<this>");
            weakHashMap.remove(context);
            WeakHashMap<Context, Map<String, Set<String>>> weakHashMap2 = C576790Md0.LIZ;
            Intrinsics.checkNotNullParameter(weakHashMap2, "<this>");
            weakHashMap2.remove(context);
            WeakHashMap<Context, Map<String, Set<String>>> weakHashMap3 = C576790Md0.LIZIZ;
            Intrinsics.checkNotNullParameter(weakHashMap3, "<this>");
            weakHashMap3.remove(context);
        }
        if (C01G4.LIZ(3)) {
            RecyclerView recyclerView = this.c;
            if (recyclerView != null) {
                recyclerView.setAdapter(null);
            }
            uV().onDestroy();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r6) {
        /*
            r5 = this;
            super.onCreate(r6)
            boolean r0 = X.C231500oA.LIZIZ
            r4 = 0
            if (r0 == 0) goto L26
            android.os.Bundle r1 = r5.getArguments()
            if (r1 == 0) goto L26
            java.lang.String r0 = "key_msg_id"
            long r2 = r1.getLong(r0)
            androidx.collection.RenamedLruCache<java.lang.Long, com.bytedance.im.core.model.Message> r0 = com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeShowActivity.h
            androidx.collection.RenamedLruCache<java.lang.Long, com.bytedance.im.core.model.Message> r1 = com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeShowActivity.h
            if (r1 == 0) goto L26
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.lang.Object r0 = r1.get(r0)
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            if (r0 != 0) goto L34
        L26:
            android.os.Bundle r1 = r5.getArguments()
            if (r1 == 0) goto L50
            java.lang.String r0 = "key_msg"
            java.lang.Object r0 = r1.get(r0)
        L32:
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
        L34:
            r5.j = r0
            android.os.Bundle r1 = r5.getArguments()
            if (r1 == 0) goto L4e
            androidx.collection.RenamedLruCache<java.lang.Long, com.bytedance.im.core.model.Message> r0 = com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeShowActivity.h
            java.lang.String r0 = "share_merge_open_path"
            java.io.Serializable r1 = r1.getSerializable(r0)
        L44:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeOpenPath
            if (r0 == 0) goto L4b
            r4 = r1
            com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeOpenPath r4 = (com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeOpenPath) r4
        L4b:
            r5.k = r4
            return
        L4e:
            r1 = r4
            goto L44
        L50:
            r0 = r4
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeFragment.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x033b  */
    /* JADX WARN: Type inference failed for: r1v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v32, types: [com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r13, android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 837
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1710760uVj.LIZ(getContext()).LJ(vV().getConversationId(), "ShareMergeFragment");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1656, viewGroup, false);
    }
}
