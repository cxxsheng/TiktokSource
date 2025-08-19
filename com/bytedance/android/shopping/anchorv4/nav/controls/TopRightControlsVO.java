package com.bytedance.android.shopping.anchorv4.nav.controls;

import X.C320580Caj;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TopRightControlsVO implements Serializable {
    public static final C320580Caj Companion = new C320580Caj();
    public ComponentDTO component;

    @SerializedName("dark_elements")
    public final TagsScrollBoxComponent darkElements;

    @SerializedName("light_elements")
    public final TagsScrollBoxComponent lightElements;
    public List<String> showExtraElement;
    public final Lazy topRightControlsMeta$delegate;

    public final TopRightControlsVO copy(TagsScrollBoxComponent tagsScrollBoxComponent, TagsScrollBoxComponent tagsScrollBoxComponent2, ComponentDTO componentDTO, List<String> list) {
        return new TopRightControlsVO(tagsScrollBoxComponent, tagsScrollBoxComponent2, componentDTO, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TopRightControlsVO)) {
            return false;
        }
        TopRightControlsVO topRightControlsVO = (TopRightControlsVO) obj;
        return Intrinsics.areEqual(this.lightElements, topRightControlsVO.lightElements) && Intrinsics.areEqual(this.darkElements, topRightControlsVO.darkElements) && Intrinsics.areEqual(this.component, topRightControlsVO.component) && Intrinsics.areEqual(this.showExtraElement, topRightControlsVO.showExtraElement);
    }

    public int hashCode() {
        TagsScrollBoxComponent tagsScrollBoxComponent = this.lightElements;
        int iHashCode = (tagsScrollBoxComponent == null ? 0 : tagsScrollBoxComponent.hashCode()) * 31;
        TagsScrollBoxComponent tagsScrollBoxComponent2 = this.darkElements;
        int iHashCode2 = (iHashCode + (tagsScrollBoxComponent2 == null ? 0 : tagsScrollBoxComponent2.hashCode())) * 31;
        ComponentDTO componentDTO = this.component;
        int iHashCode3 = (iHashCode2 + (componentDTO == null ? 0 : componentDTO.hashCode())) * 31;
        List<String> list = this.showExtraElement;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopRightControlsVO(lightElements=");
        sb.append(this.lightElements);
        sb.append(", darkElements=");
        sb.append(this.darkElements);
        sb.append(", component=");
        sb.append(this.component);
        sb.append(", showExtraElement=");
        sb.append(this.showExtraElement);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ComponentDTO getComponent() {
        return this.component;
    }

    public final TagsScrollBoxComponent getDarkElements() {
        return this.darkElements;
    }

    public final TagsScrollBoxComponent getLightElements() {
        return this.lightElements;
    }

    public final List<String> getShowExtraElement() {
        return this.showExtraElement;
    }

    public TopRightControlsVO() {
        this(null, null, null, null);
    }

    public final TopRightControlsMeta getTopRightMeta() {
        return getTopRightControlsMeta();
    }

    public final TopRightControlsMeta getTopRightControlsMeta() {
        return (TopRightControlsMeta) this.topRightControlsMeta$delegate.getValue();
    }

    public final void setComponent(ComponentDTO componentDTO) {
        this.component = componentDTO;
    }

    public final void setShowExtraElement(List<String> list) {
        this.showExtraElement = list;
    }

    public TopRightControlsVO(TagsScrollBoxComponent tagsScrollBoxComponent, TagsScrollBoxComponent tagsScrollBoxComponent2, ComponentDTO componentDTO, List<String> list) {
        this.lightElements = tagsScrollBoxComponent;
        this.darkElements = tagsScrollBoxComponent2;
        this.component = componentDTO;
        this.showExtraElement = list;
        this.topRightControlsMeta$delegate = LazyKt__LazyJVMKt.lazy(new Function0<TopRightControlsMeta>() { // from class: com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO$topRightControlsMeta$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TopRightControlsMeta invoke() {
                JsonObject meta;
                C320580Caj c320580Caj = TopRightControlsVO.Companion;
                ComponentDTO component = this.this$0.getComponent();
                c320580Caj.getClass();
                if (component != null) {
                    try {
                        VO vo = component.getVo();
                        if (vo != null) {
                            meta = vo.getMeta();
                        } else {
                            meta = null;
                        }
                        return (TopRightControlsMeta) GsonUtil.fromJson(meta, TopRightControlsMeta.class);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.nav2.con28.top16", "pamet1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                return null;
            }
        });
    }
}
