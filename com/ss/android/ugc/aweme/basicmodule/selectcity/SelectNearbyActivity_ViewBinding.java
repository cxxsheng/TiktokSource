package com.ss.android.ugc.aweme.basicmodule.selectcity;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.ui.NearbyCityPageSideBar;

/* loaded from: classes17.dex */
public class SelectNearbyActivity_ViewBinding implements Unbinder {
    public SelectNearbyActivity LIZ;

    @Override // butterknife.Unbinder
    public final void unbind() {
        SelectNearbyActivity selectNearbyActivity = this.LIZ;
        if (selectNearbyActivity != null) {
            this.LIZ = null;
            selectNearbyActivity.a = null;
            selectNearbyActivity.b = null;
            selectNearbyActivity.c = null;
            selectNearbyActivity.d = null;
            selectNearbyActivity.e = null;
            selectNearbyActivity.f = null;
            selectNearbyActivity.g = null;
            selectNearbyActivity.h = null;
            selectNearbyActivity.i = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public SelectNearbyActivity_ViewBinding(SelectNearbyActivity selectNearbyActivity, View view) {
        this.LIZ = selectNearbyActivity;
        selectNearbyActivity.a = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'mRecyclerView'", RecyclerView.class);
        selectNearbyActivity.b = Utils.findRequiredView(view, R.id.close, "field 'ivClose'");
        selectNearbyActivity.c = (DmtStatusView) Utils.findRequiredViewAsType(view, R.id.uje, "field 'mStatusView'", DmtStatusView.class);
        selectNearbyActivity.d = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.wmo, "field 'mSearchResult'", RecyclerView.class);
        selectNearbyActivity.e = (SearchBar) Utils.findRequiredViewAsType(view, R.id.w5l, "field 'mCitySearchBar'", SearchBar.class);
        selectNearbyActivity.f = (DmtStatusView) Utils.findRequiredViewAsType(view, R.id.xf__res_0x7f0a9969, "field 'mSearchStatusView'", DmtStatusView.class);
        selectNearbyActivity.g = Utils.findRequiredView(view, R.id.status_bar, "field 'mStatusBarView'");
        selectNearbyActivity.h = (NearbyCityPageSideBar) Utils.findRequiredViewAsType(view, R.id.yau, "field 'mSideBar'", NearbyCityPageSideBar.class);
        selectNearbyActivity.i = (TextView) Utils.findRequiredViewAsType(view, R.id._29t_res_0x7f0abdb1, "field 'tvSelectNearbyTitle'", TextView.class);
    }
}
