package com.bytedance.android.shopping.anchorv4.leftpan;

import X.C320530Cae;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LeftPanGuideVO implements Serializable {
    public static final C320530Cae Companion = new C320530Cae();
    public ComponentDTO component;

    @SerializedName("left_pan_guide")
    public final LeftPanGuideDisplay leftPanGuideDisplay;
    public final Lazy leftPanGuideMeta$delegate;

    public final LeftPanGuideVO copy(LeftPanGuideDisplay leftPanGuideDisplay, ComponentDTO componentDTO) {
        return new LeftPanGuideVO(leftPanGuideDisplay, componentDTO);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LeftPanGuideVO)) {
            return false;
        }
        LeftPanGuideVO leftPanGuideVO = (LeftPanGuideVO) obj;
        return Intrinsics.areEqual(this.leftPanGuideDisplay, leftPanGuideVO.leftPanGuideDisplay) && Intrinsics.areEqual(this.component, leftPanGuideVO.component);
    }

    public int hashCode() {
        LeftPanGuideDisplay leftPanGuideDisplay = this.leftPanGuideDisplay;
        int iHashCode = (leftPanGuideDisplay == null ? 0 : leftPanGuideDisplay.hashCode()) * 31;
        ComponentDTO componentDTO = this.component;
        return iHashCode + (componentDTO != null ? componentDTO.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LeftPanGuideVO(leftPanGuideDisplay=");
        sb.append(this.leftPanGuideDisplay);
        sb.append(", component=");
        sb.append(this.component);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ComponentDTO getComponent() {
        return this.component;
    }

    public final LeftPanGuideDisplay getLeftPanGuideDisplay() {
        return this.leftPanGuideDisplay;
    }

    public LeftPanGuideVO() {
        this(null, null);
    }

    public final LeftPanGuideMeta getLeftPanGuideMeta() {
        return (LeftPanGuideMeta) this.leftPanGuideMeta$delegate.getValue();
    }

    public final void setComponent(ComponentDTO componentDTO) {
        this.component = componentDTO;
    }

    public LeftPanGuideVO(LeftPanGuideDisplay leftPanGuideDisplay, ComponentDTO componentDTO) {
        this.leftPanGuideDisplay = leftPanGuideDisplay;
        this.component = componentDTO;
        this.leftPanGuideMeta$delegate = LazyKt__LazyJVMKt.lazy(new Function0<LeftPanGuideMeta>() { // from class: com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideVO$leftPanGuideMeta$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LeftPanGuideMeta invoke() {
                JsonObject meta;
                C320530Cae c320530Cae = LeftPanGuideVO.Companion;
                ComponentDTO component = this.this$0.getComponent();
                c320530Cae.getClass();
                if (component != null) {
                    try {
                        VO vo = component.getVo();
                        if (vo != null) {
                            meta = vo.getMeta();
                        } else {
                            meta = null;
                        }
                        return (LeftPanGuideMeta) GsonUtil.fromJson(meta, LeftPanGuideMeta.class);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.lef.lef2", "pamet1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                return null;
            }
        });
    }
}
