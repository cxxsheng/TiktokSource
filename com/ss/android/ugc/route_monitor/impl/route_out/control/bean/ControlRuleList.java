package com.ss.android.ugc.route_monitor.impl.route_out.control.bean;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;

/* loaded from: classes21.dex */
public final class ControlRuleList extends ArrayList<ControlRule> {
    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public final JSONArray toJsonArray$route_monitor_release() {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<ControlRule> it = iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().toJsonObject$route_monitor_release());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.be.ControlRuleList", "toJsonArray$route_monitor_release", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.LIZ(th);
        }
        return jSONArray;
    }

    public /* bridge */ boolean contains(ControlRule controlRule) {
        return super.contains((Object) controlRule);
    }

    public /* bridge */ int indexOf(ControlRule controlRule) {
        return super.indexOf((Object) controlRule);
    }

    public /* bridge */ int lastIndexOf(ControlRule controlRule) {
        return super.lastIndexOf((Object) controlRule);
    }

    public /* bridge */ boolean remove(ControlRule controlRule) {
        return super.remove((Object) controlRule);
    }

    public /* bridge */ ControlRule removeAt(int i) {
        return remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ControlRule) {
            return contains((ControlRule) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ControlRule) {
            return indexOf((ControlRule) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ControlRule) {
            return lastIndexOf((ControlRule) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ ControlRule remove(int i) {
        return removeAt(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof ControlRule) {
            return remove((ControlRule) obj);
        }
        return false;
    }
}
