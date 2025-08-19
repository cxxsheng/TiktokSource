package com.bytedance.ies.popviewmanager;

import X.AbstractC19823412aT;
import X.C11ED;
import X.C19527511Li;
import X.C19820912a4;
import X.InterfaceC19821612aB;
import com.bytedance.ies.popviewmanager.DynamicPopView;
import com.bytedance.ies.popviewmanager.DynamicPopViewTask;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DynamicPopView {

    @SerializedName("can_show_with_other_trigger_pop")
    public final boolean canShowWithOtherTriggerPop;
    public DynamicCondition condition;

    @SerializedName("lynx_controller_url")
    public String controllerSchema;
    public String description;

    @SerializedName("lynx_controller_url_timeout")
    public long lynxControllerUrlTimeout;

    @SerializedName("lynx_url_timeout")
    public long lynxUrlTimeout;
    public Integer priority;
    public volatile transient C19820912a4 registryWrapper;

    @SerializedName("lynx_url")
    public String schema;

    @SerializedName("show_timeout")
    public long showTimeout;
    public String trigger;
    public String id = "";
    public String owner = "";
    public String business = "";
    public transient String featureId = "";

    public final String getBusiness() {
        return this.business;
    }

    public final boolean getCanShowWithOtherTriggerPop() {
        return this.canShowWithOtherTriggerPop;
    }

    public final DynamicCondition getCondition() {
        return this.condition;
    }

    public final String getControllerSchema() {
        return this.controllerSchema;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getFeatureId() {
        return this.featureId;
    }

    public final String getId() {
        return this.id;
    }

    public final long getLynxControllerUrlTimeout() {
        return this.lynxControllerUrlTimeout;
    }

    public final long getLynxUrlTimeout() {
        return this.lynxUrlTimeout;
    }

    public final String getOwner() {
        return this.owner;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final long getShowTimeout() {
        return this.showTimeout;
    }

    public final String getTrigger() {
        return this.trigger;
    }

    public final boolean checkCompleteness() {
        String str = this.id;
        if (str == null || str.length() == 0 || PopViewManagerDelegate.LJIJJLI(this.trigger) == null || this.priority == null || !hasDynamicSchema()) {
            return false;
        }
        return true;
    }

    public final boolean hasDynamicSchema() {
        String str;
        String str2 = this.schema;
        if (str2 == null || str2.length() == 0 || (str = this.controllerSchema) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    public final void setBusiness(String str) {
        this.business = str;
    }

    public final void setCondition(DynamicCondition dynamicCondition) {
        this.condition = dynamicCondition;
    }

    public final void setControllerSchema(String str) {
        this.controllerSchema = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setLynxControllerUrlTimeout(long j) {
        this.lynxControllerUrlTimeout = j;
    }

    public final void setLynxUrlTimeout(long j) {
        this.lynxUrlTimeout = j;
    }

    public final void setOwner(String str) {
        this.owner = str;
    }

    public final void setPriority(Integer num) {
        this.priority = num;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setShowTimeout(long j) {
        this.showTimeout = j;
    }

    public final void setTrigger(String str) {
        this.trigger = str;
    }

    public final void setFeatureId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.featureId = str;
    }

    public final C19820912a4 getWrapper$popview_release(InterfaceC19821612aB interfaceC19821612aB, Trigger trigger) {
        if (hasDynamicSchema() && this.registryWrapper == null) {
            setWrapper(interfaceC19821612aB, trigger);
            return this.registryWrapper;
        }
        return this.registryWrapper;
    }

    private final void setWrapper(InterfaceC19821612aB interfaceC19821612aB, Trigger trigger) {
        final String str;
        final AbstractC19823412aT condition;
        final Trigger triggerLJIJJLI = trigger;
        if (hasDynamicSchema() && this.registryWrapper == null && (str = this.id) != null && str.length() != 0 && 0 == 0) {
            Integer numValueOf = this.priority;
            if (numValueOf != null || (interfaceC19821612aB != null && (numValueOf = Integer.valueOf(interfaceC19821612aB.getPriority())) != null)) {
                final int iIntValue = numValueOf.intValue();
                if (triggerLJIJJLI == null && (triggerLJIJJLI = PopViewManagerDelegate.LJIJJLI(this.trigger)) == null && (interfaceC19821612aB == null || (triggerLJIJJLI = interfaceC19821612aB.getTrigger()) == null)) {
                    return;
                }
                DynamicCondition dynamicCondition = this.condition;
                if (dynamicCondition == null || (condition = dynamicCondition.toCondition$popview_release()) == null) {
                    if (interfaceC19821612aB != null) {
                        condition = interfaceC19821612aB.getCondition();
                    } else {
                        condition = C11ED.LIZJ;
                    }
                }
                C19820912a4 c19820912a4 = new C19820912a4(new InterfaceC19821612aB() { // from class: X.12aF
                    @Override // X.InterfaceC19821612aB
                    public final C11EK getBarrierCondition() {
                        return Avoid.INSTANCE;
                    }

                    @Override // X.InterfaceC19821612aB
                    public final AbstractC19823412aT getCondition() {
                        return condition;
                    }

                    @Override // X.InterfaceC19821612aB
                    public final String getId() {
                        return str;
                    }

                    @Override // X.InterfaceC19821612aB
                    public final int getPriority() {
                        return iIntValue;
                    }

                    @Override // X.InterfaceC19821612aB
                    public final Trigger getTrigger() {
                        return triggerLJIJJLI;
                    }

                    @Override // X.InterfaceC19821612aB
                    public final AbstractC856610XcG getTask() {
                        DynamicPopView dynamicPopView = this;
                        Intrinsics.checkNotNullParameter(dynamicPopView, "dynamicPopView");
                        return new DynamicPopViewTask(dynamicPopView);
                    }
                });
                c19820912a4.LJII = true;
                String str2 = this.featureId;
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c19820912a4.LJIIIIZZ = str2;
                c19820912a4.LJFF = this.showTimeout;
                C19527511Li.LIZ(new ALambdaS870S0100000_39(c19820912a4, 416));
                this.registryWrapper = c19820912a4;
            }
        }
    }
}
