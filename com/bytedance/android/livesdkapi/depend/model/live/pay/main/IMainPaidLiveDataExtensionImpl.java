package com.bytedance.android.livesdkapi.depend.model.live.pay.main;

import X.C07WH;
import X.C0ABD;
import X.C21248617yr;
import X.C2556109tE;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.AsyncAuthData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidProductData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainPaidLiveDataExtensionImpl extends ModelExtensionBase<IPaidLiveData, IMainPaidLiveData> implements IMainPaidLiveData, C07WH {
    public AsyncAuthData asyncAuthData;
    public NullableCachedModelProperty<AsyncAuthData> asyncAuthDataDelegate;
    public int delivery;
    public long duration;
    public long maxViewDuration;
    public int paidLiveAnchorRight;
    public Map<String, C2556109tE> privilegeInfo;
    public PaidProductData productsData;
    public NullableCachedModelProperty<PaidProductData> productsDataDelegate;
    public boolean showDeliveryTip;
    public TicketData ticketSession;
    public NullableCachedModelProperty<TicketData> ticketSessionDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public final Long getAsyncAuthAB() {
        return getFlexInstance().getAsyncAuthAB();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public final C0ABD getAsyncAuthData() {
        return getFlexInstance().getAsyncAuthData();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData, com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public AsyncAuthData getAsyncAuthData() {
        return this.asyncAuthDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public final String getDataId() {
        return getFlexInstance().getDataId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public final int getDataType() {
        return getFlexInstance().getDataType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    /* renamed from: getDelivery, reason: collision with other method in class */
    public final Integer mo326getDelivery() {
        return getFlexInstance().mo326getDelivery();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    /* renamed from: getDuration, reason: collision with other method in class */
    public final Long mo327getDuration() {
        return getFlexInstance().mo327getDuration();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public final Long getKeepAliveTime() {
        return getFlexInstance().getKeepAliveTime();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    /* renamed from: getMaxViewDuration, reason: collision with other method in class */
    public final Long mo328getMaxViewDuration() {
        return getFlexInstance().mo328getMaxViewDuration();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public final int getPaidType() {
        return getFlexInstance().getPaidType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData
    public PaidProductData getProductsData() {
        return this.productsDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public final Boolean getShowDeliveryTip() {
        return getFlexInstance().getShowDeliveryTip();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public final int getSubscribeRoomViewRight() {
        return getFlexInstance().getSubscribeRoomViewRight();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public final String getSubscribeRoomWatchStatus() {
        return getFlexInstance().getSubscribeRoomWatchStatus();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public final ITicketData getTicketSession() {
        return getFlexInstance().getTicketSession();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData, com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public TicketData getTicketSession() {
        return this.ticketSessionDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public final int getViewRight() {
        return getFlexInstance().getViewRight();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public final Long needRefreshStream() {
        return getFlexInstance().needRefreshStream();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData
    public void setAsyncAuthData(AsyncAuthData asyncAuthData) {
        this.asyncAuthDataDelegate.setValue(asyncAuthData);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData
    public final void setKeepAliveTime(long j) {
        getFlexInstance().setKeepAliveTime(j);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData
    public void setProductsData(PaidProductData paidProductData) {
        this.productsDataDelegate.setValue(paidProductData);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData
    public void setTicketSession(TicketData ticketData) {
        this.ticketSessionDelegate.setValue(ticketData);
    }

    public IMainPaidLiveDataExtensionImpl() {
        this((IPaidLiveData) ((FlexModel) C21248617yr.LIZLLL(IPaidLiveData.class)));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData
    public int getDelivery() {
        FlexDataNode dataNode = getDataNode();
        IMainPaidLiveData.Companion.getClass();
        return ((Integer) dataNode.get(IMainPaidLiveData.Companion.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData
    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        IMainPaidLiveData.Companion.getClass();
        return ((Long) dataNode.get(IMainPaidLiveData.Companion.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData
    public long getMaxViewDuration() {
        FlexDataNode dataNode = getDataNode();
        IMainPaidLiveData.Companion.getClass();
        return ((Long) dataNode.get(IMainPaidLiveData.Companion.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData
    public int getPaidLiveAnchorRight() {
        FlexDataNode dataNode = getDataNode();
        IMainPaidLiveData.Companion.getClass();
        return ((Integer) dataNode.get(IMainPaidLiveData.Companion.LJI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData
    public Map<String, C2556109tE> getPrivilegeInfo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IMainPaidLiveData.Companion.getClass();
        Map<String, C2556109tE> map = (Map) dataNode.get(IMainPaidLiveData.Companion.LJII, linkedHashMap);
        if (map == null) {
            return null;
        }
        return map;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData
    /* renamed from: getShowDeliveryTip, reason: collision with other method in class */
    public boolean mo329getShowDeliveryTip() {
        FlexDataNode dataNode = getDataNode();
        IMainPaidLiveData.Companion.getClass();
        return ((Boolean) dataNode.get(IMainPaidLiveData.Companion.LJFF, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData
    public void setDelivery(int i) {
        FlexDataNode dataNode = getDataNode();
        IMainPaidLiveData.Companion.getClass();
        dataNode.set(IMainPaidLiveData.Companion.LJ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData
    public void setDuration(long j) {
        FlexDataNode dataNode = getDataNode();
        IMainPaidLiveData.Companion.getClass();
        dataNode.set(IMainPaidLiveData.Companion.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData
    public void setMaxViewDuration(long j) {
        FlexDataNode dataNode = getDataNode();
        IMainPaidLiveData.Companion.getClass();
        dataNode.set(IMainPaidLiveData.Companion.LIZJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData
    public void setPaidLiveAnchorRight(int i) {
        FlexDataNode dataNode = getDataNode();
        IMainPaidLiveData.Companion.getClass();
        dataNode.set(IMainPaidLiveData.Companion.LJI, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData
    public void setPrivilegeInfo(Map<String, C2556109tE> map) {
        if (map == null) {
            map = null;
        }
        FlexDataNode dataNode = getDataNode();
        IMainPaidLiveData.Companion.getClass();
        dataNode.set(IMainPaidLiveData.Companion.LJII, map);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData
    public void setShowDeliveryTip(boolean z) {
        FlexDataNode dataNode = getDataNode();
        IMainPaidLiveData.Companion.getClass();
        dataNode.set(IMainPaidLiveData.Companion.LJFF, Boolean.valueOf(z));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainPaidLiveDataExtensionImpl(IPaidLiveData flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMainPaidLiveData.Companion.getClass();
        this.ticketSessionDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMainPaidLiveData.Companion.LIZLLL, null);
        this.asyncAuthDataDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMainPaidLiveData.Companion.LJIIIIZZ, null);
        this.productsDataDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMainPaidLiveData.Companion.LJIIIZ, null);
    }
}
