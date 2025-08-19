package com.oplus.pantanal.seedling.update;

import com.oplus.pantanal.seedling.bean.CancelPanelActionConfigEnum;
import com.oplus.pantanal.seedling.bean.PanelActionEnum;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Deprecated;

/* loaded from: classes43.dex */
public final class SeedlingCardOptions {
    public static final Companion Companion = new Companion();
    public CancelPanelActionConfigEnum cancelPanelActionConfig;
    public Integer controlAction;
    public String dataSourcePkgName;
    public Map<String, ? extends Object> extensibleActionMap;
    public Long focusTimestamp;
    public Integer grade;
    public boolean isMilestone;
    public Map<SeedlingHostEnum, Boolean> lockScreenShowHostMap;
    public List<Integer> notificationIdList;
    public String pageId;
    public Map<PanelActionEnum, ? extends CancelPanelActionConfigEnum> panelActionConfigMap;
    public int remindType;
    public boolean requestHideStatusBar;
    public Boolean requestShowPanel;
    public boolean shouldFocus;
    public Map<SeedlingHostEnum, Boolean> showHostMap;

    public static final class Companion {
    }

    public SeedlingCardOptions(String str, String str2, boolean z, Boolean bool, boolean z2, Integer num, List<Integer> list, Map<SeedlingHostEnum, Boolean> map, Map<SeedlingHostEnum, Boolean> map2, CancelPanelActionConfigEnum cancelPanelActionConfigEnum, Map<PanelActionEnum, ? extends CancelPanelActionConfigEnum> map3, Integer num2, int i, boolean z3, Long l, Map<String, ? extends Object> map4) {
        this.pageId = str;
        this.dataSourcePkgName = str2;
        this.isMilestone = z;
        this.requestShowPanel = bool;
        this.requestHideStatusBar = z2;
        this.grade = num;
        this.notificationIdList = list;
        this.showHostMap = map;
        this.lockScreenShowHostMap = map2;
        this.cancelPanelActionConfig = cancelPanelActionConfigEnum;
        this.panelActionConfigMap = map3;
        this.controlAction = num2;
        this.remindType = i;
        this.shouldFocus = z3;
        this.focusTimestamp = l;
        this.extensibleActionMap = map4;
    }

    @Deprecated(message = "use panelActionConfigMap instead")
    public static /* synthetic */ void getCancelPanelActionConfig$annotations() {
    }

    private Object[] getObjects() {
        return new Object[]{this.pageId, this.dataSourcePkgName, Boolean.valueOf(this.isMilestone), this.requestShowPanel, Boolean.valueOf(this.requestHideStatusBar), this.grade, this.notificationIdList, this.showHostMap, this.lockScreenShowHostMap, this.cancelPanelActionConfig, this.panelActionConfigMap, this.controlAction, Integer.valueOf(this.remindType), Boolean.valueOf(this.shouldFocus), this.focusTimestamp, this.extensibleActionMap};
    }

    public final SeedlingCardOptions copy(String str, String str2, boolean z, Boolean bool, boolean z2, Integer num, List<Integer> list, Map<SeedlingHostEnum, Boolean> map, Map<SeedlingHostEnum, Boolean> map2, CancelPanelActionConfigEnum cancelPanelActionConfigEnum, Map<PanelActionEnum, ? extends CancelPanelActionConfigEnum> map3, Integer num2, int i, boolean z3, Long l, Map<String, ? extends Object> map4) {
        return new SeedlingCardOptions(str, str2, z, bool, z2, num, list, map, map2, cancelPanelActionConfigEnum, map3, num2, i, z3, l, map4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SeedlingCardOptions) {
            return CheckNpe.checkEqual(((SeedlingCardOptions) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final CancelPanelActionConfigEnum getCancelPanelActionConfig() {
        return this.cancelPanelActionConfig;
    }

    public final Integer getControlAction() {
        return this.controlAction;
    }

    public final String getDataSourcePkgName() {
        return this.dataSourcePkgName;
    }

    public final Map<String, Object> getExtensibleActionMap() {
        return this.extensibleActionMap;
    }

    public final Long getFocusTimestamp() {
        return this.focusTimestamp;
    }

    public final Integer getGrade() {
        return this.grade;
    }

    public final Map<SeedlingHostEnum, Boolean> getLockScreenShowHostMap() {
        return this.lockScreenShowHostMap;
    }

    public final List<Integer> getNotificationIdList() {
        return this.notificationIdList;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final Map<PanelActionEnum, CancelPanelActionConfigEnum> getPanelActionConfigMap() {
        return this.panelActionConfigMap;
    }

    public final int getRemindType() {
        return this.remindType;
    }

    public final boolean getRequestHideStatusBar() {
        return this.requestHideStatusBar;
    }

    public final Boolean getRequestShowPanel() {
        return this.requestShowPanel;
    }

    public final boolean getShouldFocus() {
        return this.shouldFocus;
    }

    public final Map<SeedlingHostEnum, Boolean> getShowHostMap() {
        return this.showHostMap;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public final boolean isMilestone() {
        return this.isMilestone;
    }

    public final void setCancelPanelActionConfig(CancelPanelActionConfigEnum cancelPanelActionConfigEnum) {
        this.cancelPanelActionConfig = cancelPanelActionConfigEnum;
    }

    public final void setControlAction(Integer num) {
        this.controlAction = num;
    }

    public final void setDataSourcePkgName(String str) {
        this.dataSourcePkgName = str;
    }

    public final void setExtensibleActionMap(Map<String, ? extends Object> map) {
        this.extensibleActionMap = map;
    }

    public final void setFocusTimestamp(Long l) {
        this.focusTimestamp = l;
    }

    public final void setGrade(Integer num) {
        this.grade = num;
    }

    public final void setLockScreenShowHostMap(Map<SeedlingHostEnum, Boolean> map) {
        this.lockScreenShowHostMap = map;
    }

    public final void setMilestone(boolean z) {
        this.isMilestone = z;
    }

    public final void setNotificationIdList(List<Integer> list) {
        this.notificationIdList = list;
    }

    public final void setPageId(String str) {
        this.pageId = str;
    }

    public final void setPanelActionConfigMap(Map<PanelActionEnum, ? extends CancelPanelActionConfigEnum> map) {
        this.panelActionConfigMap = map;
    }

    public final void setRemindType(int i) {
        this.remindType = i;
    }

    public final void setRequestHideStatusBar(boolean z) {
        this.requestHideStatusBar = z;
    }

    public final void setRequestShowPanel(Boolean bool) {
        this.requestShowPanel = bool;
    }

    public final void setShouldFocus(boolean z) {
        this.shouldFocus = z;
    }

    public final void setShowHostMap(Map<SeedlingHostEnum, Boolean> map) {
        this.showHostMap = map;
    }

    public String toString() {
        return CheckNpe.toStringFormat("SeedlingCardOptions:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public SeedlingCardOptions() {
        this(null, null, false, null, false, null, null, null, null, null, null, null, 0, false, null, null);
    }
}
