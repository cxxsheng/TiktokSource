package com.bytedance.ies.sdk.widgets.priority;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes46.dex */
public class PriorityModule implements Cloneable {
    public List<WidgetScene> scenes;
    public boolean splitFrame;

    public static class WidgetInfo {
        public boolean isAsync;
        public boolean isBlockGroup;
        public boolean isBlockWidget;
        public int priority;
        public String widget;
    }

    public static class WidgetScene implements Cloneable {
        public List<String> frameLoadList;
        public String operator;
        public List<Opportunity> opportunity;
        public String sceneName;

        public Object clone() {
            return super.clone();
        }

        public boolean isEmpty() {
            List<Opportunity> list = this.opportunity;
            if (list != null && !list.isEmpty()) {
                return false;
            }
            return true;
        }

        public void removeGroups(List<Opportunity> list) {
            for (Opportunity opportunity : list) {
                Opportunity opportunity2 = getOpportunity(opportunity.opName);
                if (opportunity2 != null) {
                    opportunity2.removeGroups(opportunity.groups);
                }
            }
        }

        public Opportunity getOpportunity(String str) {
            if (!isEmpty() && !TextUtils.isEmpty(str)) {
                for (Opportunity opportunity : this.opportunity) {
                    if (TextUtils.equals(str, opportunity.opName)) {
                        return opportunity;
                    }
                }
            }
            return null;
        }

        public int getWidgetLevel(String str) {
            String str2;
            if (!isEmpty() && !TextUtils.isEmpty(str)) {
                Iterator<Opportunity> it = this.opportunity.iterator();
                loop0: while (true) {
                    if (it.hasNext()) {
                        Opportunity next = it.next();
                        List<WidgetGroup> list = next.groups;
                        if (list != null) {
                            Iterator<WidgetGroup> it2 = list.iterator();
                            while (it2.hasNext()) {
                                List<WidgetInfo> list2 = it2.next().widgets;
                                if (list2 != null) {
                                    Iterator<WidgetInfo> it3 = list2.iterator();
                                    while (it3.hasNext()) {
                                        if (TextUtils.equals(str, it3.next().widget)) {
                                            str2 = next.opName;
                                            break loop0;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        str2 = null;
                        break;
                    }
                }
                return PriorityModule.opNameToLevel(str2);
            }
            return -1;
        }
    }

    public Object clone() {
        return super.clone();
    }

    public static class Opportunity {
        public List<WidgetGroup> groups;
        public String opName;

        public boolean isEmpty() {
            List<WidgetGroup> list = this.groups;
            if (list != null && !list.isEmpty()) {
                return false;
            }
            return true;
        }

        public List<WidgetInfo> getAllWidgets() {
            if (isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (WidgetGroup widgetGroup : this.groups) {
                if (!widgetGroup.isEmpty()) {
                    arrayList.addAll(widgetGroup.widgets);
                }
            }
            return arrayList;
        }

        public boolean isValidate() {
            if (!TextUtils.equals(this.opName, "p0") && !TextUtils.equals(this.opName, "p1") && !TextUtils.equals(this.opName, "p2") && !TextUtils.equals(this.opName, "other")) {
                return false;
            }
            return true;
        }

        public void addGroup(WidgetGroup widgetGroup) {
            if (widgetGroup == null) {
                return;
            }
            if (this.groups == null) {
                this.groups = new ArrayList();
            }
            this.groups.add(widgetGroup);
            Collections.sort(this.groups, new Comparator<WidgetGroup>() { // from class: com.bytedance.ies.sdk.widgets.priority.PriorityModule.Opportunity.1
                @Override // java.util.Comparator
                public int compare(WidgetGroup widgetGroup2, WidgetGroup widgetGroup3) {
                    return widgetGroup2.priority - widgetGroup3.priority;
                }
            });
        }

        public void removeGroups(List<WidgetGroup> list) {
            if (list != null && !list.isEmpty()) {
                Iterator<WidgetGroup> it = list.iterator();
                while (it.hasNext()) {
                    removeGroup(it.next().groupName);
                }
            }
        }

        public void addGroups(List<WidgetGroup> list) {
            if (list != null && !list.isEmpty()) {
                if (this.groups == null) {
                    this.groups = new ArrayList();
                }
                for (WidgetGroup widgetGroup : list) {
                    if (!hasGroup(widgetGroup)) {
                        this.groups.add(widgetGroup);
                    }
                }
            }
        }

        public WidgetGroup getGroup(String str) {
            if (!isEmpty() && !TextUtils.isEmpty(str)) {
                for (WidgetGroup widgetGroup : this.groups) {
                    if (TextUtils.equals(str, widgetGroup.groupName)) {
                        return widgetGroup;
                    }
                }
            }
            return null;
        }

        public boolean hasGroup(WidgetGroup widgetGroup) {
            if (widgetGroup == null) {
                return false;
            }
            Iterator<WidgetGroup> it = this.groups.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(widgetGroup.groupName, it.next().groupName)) {
                    return true;
                }
            }
            return false;
        }

        public void removeGroup(String str) {
            WidgetGroup next;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Iterator<WidgetGroup> it = this.groups.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (TextUtils.equals(str, next.groupName)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            this.groups.remove(next);
        }
    }

    public static class WidgetGroup {
        public String groupName;
        public String operator;
        public int priority;
        public boolean showTogether;
        public List<WidgetInfo> widgets;

        public boolean isEmpty() {
            List<WidgetInfo> list = this.widgets;
            if (list != null && !list.isEmpty()) {
                return false;
            }
            return true;
        }

        public void removeWidgets(List<WidgetInfo> list) {
            if (list != null && !list.isEmpty()) {
                Iterator<WidgetInfo> it = list.iterator();
                while (it.hasNext()) {
                    removeWidget(it.next().widget);
                }
            }
        }

        public void addWidgets(List<WidgetInfo> list) {
            if (list != null && !list.isEmpty()) {
                if (this.widgets == null) {
                    this.widgets = new ArrayList();
                }
                for (WidgetInfo widgetInfo : list) {
                    if (!hasWidget(widgetInfo)) {
                        this.widgets.add(widgetInfo);
                    }
                }
                Collections.sort(this.widgets, new Comparator<WidgetInfo>() { // from class: com.bytedance.ies.sdk.widgets.priority.PriorityModule.WidgetGroup.1
                    @Override // java.util.Comparator
                    public int compare(WidgetInfo widgetInfo2, WidgetInfo widgetInfo3) {
                        return widgetInfo2.priority - widgetInfo3.priority;
                    }
                });
            }
        }

        public boolean hasWidget(WidgetInfo widgetInfo) {
            List<WidgetInfo> list = this.widgets;
            if (list != null && !list.isEmpty()) {
                Iterator<WidgetInfo> it = this.widgets.iterator();
                while (it.hasNext()) {
                    if (TextUtils.equals(widgetInfo.widget, it.next().widget)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void removeWidget(String str) {
            WidgetInfo next;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Iterator<WidgetInfo> it = this.widgets.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (TextUtils.equals(str, next.widget)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            this.widgets.remove(next);
        }
    }

    public boolean isEmpty() {
        List<WidgetScene> list = this.scenes;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        return true;
    }

    public void addScene(WidgetScene widgetScene) {
        if (this.scenes == null) {
            this.scenes = new ArrayList();
        }
        if (!hasScene(widgetScene)) {
            this.scenes.add(widgetScene);
        }
    }

    public static int opNameToLevel(String str) {
        if (TextUtils.equals(str, "p0")) {
            return 0;
        }
        if (TextUtils.equals(str, "p1")) {
            return 1;
        }
        if (TextUtils.equals(str, "p2")) {
            return 2;
        }
        if (TextUtils.equals(str, "other")) {
            return 3;
        }
        return -1;
    }

    public WidgetScene getScene(String str) {
        if (!isEmpty() && !TextUtils.isEmpty(str)) {
            for (WidgetScene widgetScene : this.scenes) {
                if (TextUtils.equals(str, widgetScene.sceneName)) {
                    return widgetScene;
                }
            }
        }
        return null;
    }

    public boolean hasScene(WidgetScene widgetScene) {
        if (widgetScene == null) {
            return false;
        }
        Iterator<WidgetScene> it = this.scenes.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(widgetScene.sceneName, it.next().sceneName)) {
                return true;
            }
        }
        return false;
    }

    public void removeScene(String str) {
        WidgetScene next;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator<WidgetScene> it = this.scenes.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (TextUtils.equals(str, next.sceneName)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        this.scenes.remove(next);
    }
}
