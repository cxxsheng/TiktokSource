package com.ss.android.ugc.aweme.partshow.helper.delegate;

import X.AbstractC1176710gcM;
import X.C03JV;
import X.C0Z8X;
import X.C1163530gH6;
import X.C1170520gSN;
import X.C1170590gSU;
import X.C1176640gcF;
import X.C1176650gcG;
import X.C1176660gcH;
import X.C1176690gcK;
import X.C1176740gcP;
import X.C1177570gdk;
import X.C1178010geS;
import X.C2401111IsM;
import X.C880720Ya3;
import X.InterfaceC1176720gcN;
import X.InterfaceC1917900ztp;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchPresentContainerHeaderViewType;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.life.service.SearchLifeService;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout;
import com.ss.android.ugc.aweme.partshow.widget.ShowState;
import com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchPartShowManagerDelegate extends AbstractC1176710gcM {
    public SearchPartShowLayout c;
    public C1163530gH6 d;

    @Override // X.AbstractC1176710gcM, X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onStart() {
        C1170590gSU.LIZIZ = false;
        super.onStart();
    }

    @Override // X.AbstractC1176710gcM, X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onStop() {
        super.onStop();
        C1170590gSU.LIZIZ = true;
    }

    @Override // X.AbstractC1176710gcM, X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onDestroy() {
        super.onDestroy();
        if (this.d != null) {
            FragmentActivity activity = this.a;
            Intrinsics.checkNotNullParameter(activity, "activity");
        }
    }

    public final void LIZLLL() {
        ShowState value;
        C1178010geS searchPartShowGestureHandleManager;
        MutableLiveData<ShowState> mutableLiveData;
        SearchPartShowLayout searchPartShowLayout = this.c;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (mutableLiveData = searchPartShowGestureHandleManager.LIZIZ) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (value == ShowState.STATE_FULL) {
            FragmentActivity activity = this.a;
            Intrinsics.checkNotNullParameter(activity, "activity");
            StatusBarUtils.setTransparent(activity);
            ImmersionBar immersionBarWith = ImmersionBar.with(this.a);
            immersionBarWith.statusBarDarkFont(!C0Z8X.LIZ(this.a));
            immersionBarWith.init();
            return;
        }
        FragmentActivity activity2 = this.a;
        Intrinsics.checkNotNullParameter(activity2, "activity");
        StatusBarUtils.setTransparent(activity2);
        ImmersionBar immersionBarWith2 = ImmersionBar.with(this.a);
        immersionBarWith2.statusBarDarkFont(C0Z8X.LIZ(this.a));
        immersionBarWith2.init();
    }

    @Override // X.InterfaceC1176720gcN
    public final void onCreate(Bundle bundle) {
        C1178010geS searchPartShowGestureHandleManager;
        MutableLiveData<ShowState> mutableLiveData;
        SearchPartShowResultActivity searchPartShowResultActivity;
        C1163530gH6 c1163530gH6LIZ = C880720Ya3.LIZ(this.a);
        this.d = c1163530gH6LIZ;
        if (c1163530gH6LIZ != null) {
            FragmentActivity activity = this.a;
            Intrinsics.checkNotNullParameter(activity, "activity");
            JSONObject jSONObject = null;
            int intExtra = activity.getIntent().getIntExtra("video_items_params_id", -1);
            Map<Integer, WeakReference<VideoItemParams>> map = C1170520gSN.LIZ;
            WeakReference<VideoItemParams> weakReference = (WeakReference) ((LinkedHashMap) map).get(Integer.valueOf(intExtra));
            map.remove(Integer.valueOf(intExtra));
            c1163530gH6LIZ.i = weakReference;
            if ((activity instanceof SearchPartShowResultActivity) && (searchPartShowResultActivity = (SearchPartShowResultActivity) activity) != null) {
                jSONObject = searchPartShowResultActivity.S;
            }
            c1163530gH6LIZ.j = jSONObject;
        }
        Iterator it = ((HashSet) this.b).iterator();
        while (it.hasNext()) {
            ((InterfaceC1176720gcN) it.next()).onCreate(bundle);
        }
        SearchPartShowLayout searchPartShowLayout = (SearchPartShowLayout) this.a.findViewById(R.id.xdp);
        this.c = searchPartShowLayout;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (mutableLiveData = searchPartShowGestureHandleManager.LIZIZ) != null) {
            mutableLiveData.observe(this.a, new C03JV(new ALambdaS910S0100000_26(this, 224)));
        }
        InterfaceC1917900ztp interfaceC1917900ztpLLJLL = C2401111IsM.LIZIZ.LLJLL();
        if (interfaceC1917900ztpLLJLL != null) {
            interfaceC1917900ztpLLJLL.Ff0(NearbyHalfType.SEARCH_HALF);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPartShowManagerDelegate(FragmentActivity activity, SearchEnterParam searchEnterParam) {
        InterfaceC1176720gcN c1176650gcG;
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (searchEnterParam != null && searchEnterParam.isLife7Page() == 1) {
            Iterator<T> it = SearchLifeService.LJIIJ().LIZJ(activity, searchEnterParam).iterator();
            while (it.hasNext()) {
                ((HashSet) this.b).add(it.next());
            }
            return;
        }
        ((HashSet) this.b).add(new SearchPartShowFeedVideoScaleDelegate(activity));
        ((HashSet) this.b).add(new C1177570gdk(activity));
        ((HashSet) this.b).add(new SearchPartShowVideoPlayDelegate(activity));
        ((HashSet) this.b).add(new C1176660gcH(activity));
        ((HashSet) this.b).add(new SearchPartShowFixFullScreenDelegate(activity));
        Set<InterfaceC1176720gcN> set = this.b;
        if (((Number) SearchPresentContainerHeaderViewType.LIZ.getValue()).intValue() == 0) {
            c1176650gcG = new C1176640gcF(activity);
        } else {
            c1176650gcG = new C1176650gcG(activity);
        }
        ((HashSet) set).add(c1176650gcG);
        ((HashSet) this.b).add(new C1176690gcK(activity));
        ((HashSet) this.b).add(new C1176740gcP(activity));
    }
}
