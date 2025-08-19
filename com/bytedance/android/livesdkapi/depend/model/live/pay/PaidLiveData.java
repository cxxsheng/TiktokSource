package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C2556109tE;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes34.dex */
public class PaidLiveData extends FlexModelBase<IPaidLiveData> implements IPaidLiveData {
    public String dataId;
    public int dataType;

    @SerializedName("paid_type")
    public int paidType;

    @SerializedName("view_right")
    public int viewRight;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public String getDataId() {
        return this.dataId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public int getDataType() {
        return this.dataType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public int getPaidType() {
        return this.paidType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public int getViewRight() {
        return this.viewRight;
    }

    public PaidLiveData() {
        super(IPaidLiveData.class);
        this.dataId = "";
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public AsyncAuthData getAsyncAuthData() {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null && iMainPaidLiveData.getAsyncAuthData() != null) {
            return iMainPaidLiveData.getAsyncAuthData();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    /* renamed from: getDelivery */
    public Integer mo326getDelivery() {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            return Integer.valueOf(iMainPaidLiveData.getDelivery());
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    /* renamed from: getDuration */
    public Long mo327getDuration() {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            return Long.valueOf(iMainPaidLiveData.getDuration());
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    /* renamed from: getMaxViewDuration */
    public Long mo328getMaxViewDuration() {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            return Long.valueOf(iMainPaidLiveData.getMaxViewDuration());
        }
        return null;
    }

    public Integer getPaidLiveAnchorRight() {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            return Integer.valueOf(iMainPaidLiveData.getPaidLiveAnchorRight());
        }
        return null;
    }

    public PaidProductData getPaidProductData() {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            try {
                return iMainPaidLiveData.getProductsData();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.pay1.pai2", "gpai1pro5d", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public Map<String, C2556109tE> getPrivilegeInfo() {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            return iMainPaidLiveData.getPrivilegeInfo();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public Boolean getShowDeliveryTip() {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            return Boolean.valueOf(iMainPaidLiveData.mo329getShowDeliveryTip());
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public ITicketData getTicketSession() {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            return iMainPaidLiveData.getTicketSession();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public Long getAsyncAuthAB() {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null && iMainPaidLiveData.getAsyncAuthData() != null) {
            return Long.valueOf(iMainPaidLiveData.getAsyncAuthData().asyncAuthAB);
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public Long getKeepAliveTime() {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null && iMainPaidLiveData.getAsyncAuthData() != null) {
            return Long.valueOf(iMainPaidLiveData.getAsyncAuthData().keepAliveTime);
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public int getSubscribeRoomViewRight() {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            try {
                return iMainPaidLiveData.getPrivilegeInfo().get(String.valueOf(101)).h.f1336m.a;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.pay1.pai2", "gsub1rovri", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public String getSubscribeRoomWatchStatus() {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            try {
                return iMainPaidLiveData.getPrivilegeInfo().get(String.valueOf(101)).LIZIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.pay1.pai2", "gsub1rowatsta", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public Long getTempWatchBuffer() {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null && iMainPaidLiveData.getAsyncAuthData() != null) {
            return Long.valueOf(iMainPaidLiveData.getAsyncAuthData().tempWatchBuffer);
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public Long needRefreshStream() {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null && iMainPaidLiveData.getAsyncAuthData() != null) {
            return Long.valueOf(iMainPaidLiveData.getAsyncAuthData().needRefreshStream);
        }
        return 0L;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidLiveData{paidType=");
        sb.append(this.paidType);
        sb.append(", viewRight=");
        sb.append(this.viewRight);
        sb.append(", dataType=");
        sb.append(this.dataType);
        sb.append(", dataId='");
        sb.append(this.dataId);
        sb.append(", keepAliveTime=");
        sb.append(getKeepAliveTime());
        sb.append(", asyncAuthAb=");
        sb.append(getAsyncAuthAB());
        sb.append(", buffer=");
        sb.append(getTempWatchBuffer());
        sb.append(", needRefreshStream=");
        sb.append(needRefreshStream());
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAsyncAuthData(AsyncAuthData asyncAuthData) {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            iMainPaidLiveData.setAsyncAuthData(asyncAuthData);
        }
    }

    public void setDelivery(int i) {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            iMainPaidLiveData.setDelivery(i);
        }
    }

    public void setDuration(long j) {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            iMainPaidLiveData.setDuration(j);
        }
    }

    public void setPaidLiveAnchorRight(int i) {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            iMainPaidLiveData.setPaidLiveAnchorRight(i);
        }
    }

    public void setPrivilegeInfo(Map<String, C2556109tE> map) {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            iMainPaidLiveData.setPrivilegeInfo(map);
        }
    }

    public void setShowDeliveryTip(boolean z) {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            iMainPaidLiveData.setShowDeliveryTip(z);
        }
    }

    public void setTicketSession(TicketData ticketData) {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null) {
            iMainPaidLiveData.setTicketSession(ticketData);
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public void setKeepAliveTime(long j) {
        IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) castToOrNull(IMainPaidLiveData.class);
        if (iMainPaidLiveData != null && iMainPaidLiveData.getAsyncAuthData() != null) {
            iMainPaidLiveData.getAsyncAuthData().keepAliveTime = j;
        }
    }
}
