package com.bytedance.android.shopping.anchorv4.components;

import X.C322570Cdw;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.model.response.anchorv3.VideoModelStruct;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SmallVideoWindowVO implements Serializable {
    public static final C322570Cdw Companion = new C322570Cdw();
    public ComponentDTO component;
    public final Lazy smallVideoWindowMeta$delegate;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final VideoModelStruct videoModel;

    @SerializedName("video_track_meta")
    public final Map<String, Object> videoTrackMeta;

    public final SmallVideoWindowVO copy(VideoModelStruct videoModelStruct, Map<String, ? extends Object> map, ComponentDTO componentDTO) {
        return new SmallVideoWindowVO(videoModelStruct, map, componentDTO);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmallVideoWindowVO)) {
            return false;
        }
        SmallVideoWindowVO smallVideoWindowVO = (SmallVideoWindowVO) obj;
        return Intrinsics.areEqual(this.videoModel, smallVideoWindowVO.videoModel) && Intrinsics.areEqual(this.videoTrackMeta, smallVideoWindowVO.videoTrackMeta) && Intrinsics.areEqual(this.component, smallVideoWindowVO.component);
    }

    public int hashCode() {
        VideoModelStruct videoModelStruct = this.videoModel;
        int iHashCode = (videoModelStruct == null ? 0 : videoModelStruct.hashCode()) * 31;
        Map<String, Object> map = this.videoTrackMeta;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        ComponentDTO componentDTO = this.component;
        return iHashCode2 + (componentDTO != null ? componentDTO.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmallVideoWindowVO(videoModel=");
        sb.append(this.videoModel);
        sb.append(", videoTrackMeta=");
        sb.append(this.videoTrackMeta);
        sb.append(", component=");
        sb.append(this.component);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ComponentDTO getComponent() {
        return this.component;
    }

    public final VideoModelStruct getVideoModel() {
        return this.videoModel;
    }

    public final Map<String, Object> getVideoTrackMeta() {
        return this.videoTrackMeta;
    }

    public SmallVideoWindowVO() {
        this(null, null, null);
    }

    public final SmallVideoWindowMeta getSmallVideoWindowMeta() {
        return (SmallVideoWindowMeta) this.smallVideoWindowMeta$delegate.getValue();
    }

    public final void setComponent(ComponentDTO componentDTO) {
        this.component = componentDTO;
    }

    public SmallVideoWindowVO(VideoModelStruct videoModelStruct, Map<String, ? extends Object> map, ComponentDTO componentDTO) {
        this.videoModel = videoModelStruct;
        this.videoTrackMeta = map;
        this.component = componentDTO;
        this.smallVideoWindowMeta$delegate = LazyKt__LazyJVMKt.lazy(new Function0<SmallVideoWindowMeta>() { // from class: com.bytedance.android.shopping.anchorv4.components.SmallVideoWindowVO$smallVideoWindowMeta$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SmallVideoWindowMeta invoke() {
                JsonObject meta;
                C322570Cdw c322570Cdw = SmallVideoWindowVO.Companion;
                ComponentDTO component = this.this$0.getComponent();
                c322570Cdw.getClass();
                if (component != null) {
                    try {
                        VO vo = component.getVo();
                        if (vo != null) {
                            meta = vo.getMeta();
                        } else {
                            meta = null;
                        }
                        return (SmallVideoWindowMeta) GsonUtil.fromJson(meta, SmallVideoWindowMeta.class);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.com7.sma39", "pamet1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                return null;
            }
        });
    }
}
