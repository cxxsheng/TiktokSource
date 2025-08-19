package com.bytedance.locallife.aweme.groupon.container.impl.model;

import X.C973600bKl;
import X.C976630bPe;
import X.InterfaceC972330bIi;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.TopToolsEntranceStruct;
import com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol.GrouponNode;
import com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol.GrouponSessionType;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance.C2ActivityEntranceData;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.commondialog.ClickThroughDialogDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.TabActivityBgStruct;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.fence.NearbyC2SearchStyleConfig;
import java.util.List;
import java.util.Map;

/* loaded from: classes17.dex */
public final class NearbyC2HomepageResponse extends BaseResponse implements InterfaceC972330bIi {
    public final boolean a = true;
    public Extra b;
    public LogPbBean c;
    public NearbyCities.CityBean d;
    public TabActivityBgStruct e;
    public NearbyC2SearchStyleConfig f;
    public List<C2ActivityEntranceData> g;
    public List<C976630bPe> h;
    public FeedTabConfig i;
    public Map<Integer, ? extends List<C976630bPe>> j;
    public Map<Integer, GrouponNode> k;
    public List<PopupDataStruct> l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f7954m;
    public List<PopupDataStruct> n;
    public List<ClickThroughDialogDataStruct> o;
    public NearbyC2HomepageInfo p;
    public TopToolsEntranceStruct q;
    public long r;
    public long s;

    @Override // X.InterfaceC972330bIi
    public final void setRefreshEvent(C973600bKl c973600bKl) {
    }

    @Override // X.InterfaceC972330bIi
    public final boolean isSuc() {
        return this.a;
    }

    public NearbyC2HomepageResponse() {
        GrouponSessionType.UPDATE.getValue();
    }
}
