package com.ss.ugc.effectplatform.model.net;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PreloadResponseModel implements Serializable {
    public Busi_info busi_info;
    public DeleteCmd delete_cmd;
    public List<PreloadResourceList> preload_resource_list;
    public Long protection_period;

    public final PreloadResponseModel copy(List<PreloadResourceList> list, DeleteCmd deleteCmd, Busi_info busi_info, Long l) {
        return new PreloadResponseModel(list, deleteCmd, busi_info, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreloadResponseModel)) {
            return false;
        }
        PreloadResponseModel preloadResponseModel = (PreloadResponseModel) obj;
        return Intrinsics.areEqual(this.preload_resource_list, preloadResponseModel.preload_resource_list) && Intrinsics.areEqual(this.delete_cmd, preloadResponseModel.delete_cmd) && Intrinsics.areEqual(this.busi_info, preloadResponseModel.busi_info) && Intrinsics.areEqual(this.protection_period, preloadResponseModel.protection_period);
    }

    public int hashCode() {
        List<PreloadResourceList> list = this.preload_resource_list;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        DeleteCmd deleteCmd = this.delete_cmd;
        int iHashCode2 = (iHashCode + (deleteCmd == null ? 0 : deleteCmd.hashCode())) * 31;
        Busi_info busi_info = this.busi_info;
        int iHashCode3 = (iHashCode2 + (busi_info == null ? 0 : busi_info.hashCode())) * 31;
        Long l = this.protection_period;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadResponseModel(preload_resource_list=");
        sb.append(this.preload_resource_list);
        sb.append(", delete_cmd=");
        sb.append(this.delete_cmd);
        sb.append(", busi_info=");
        sb.append(this.busi_info);
        sb.append(", protection_period=");
        sb.append(this.protection_period);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Busi_info getBusi_info() {
        return this.busi_info;
    }

    public final DeleteCmd getDelete_cmd() {
        return this.delete_cmd;
    }

    public final List<PreloadResourceList> getPreload_resource_list() {
        return this.preload_resource_list;
    }

    public final Long getProtection_period() {
        return this.protection_period;
    }

    public PreloadResponseModel() {
        this(null, null, null, 0L);
    }

    public final void setBusi_info(Busi_info busi_info) {
        this.busi_info = busi_info;
    }

    public final void setDelete_cmd(DeleteCmd deleteCmd) {
        this.delete_cmd = deleteCmd;
    }

    public final void setPreload_resource_list(List<PreloadResourceList> list) {
        this.preload_resource_list = list;
    }

    public final void setProtection_period(Long l) {
        this.protection_period = l;
    }

    public PreloadResponseModel(List<PreloadResourceList> list, DeleteCmd deleteCmd, Busi_info busi_info, Long l) {
        this.preload_resource_list = list;
        this.delete_cmd = deleteCmd;
        this.busi_info = busi_info;
        this.protection_period = l;
    }
}
