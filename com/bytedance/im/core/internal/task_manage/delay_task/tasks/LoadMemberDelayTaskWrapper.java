package com.bytedance.im.core.internal.task_manage.delay_task.tasks;

import android.text.TextUtils;
import com.bytedance.im.core.internal.task_manage.delay_task.base.AbsDelayTaskWrapper;
import com.bytedance.im.core.mi.IMSdkContext;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes37.dex */
public class LoadMemberDelayTaskWrapper extends AbsDelayTaskWrapper<String> {
    public final Set<String> b;

    @Override // com.bytedance.im.core.internal.task_manage.delay_task.base.AbsDelayTaskWrapper
    public final void i3() {
        if (!((CopyOnWriteArraySet) this.b).isEmpty()) {
            Iterator it = ((CopyOnWriteArraySet) this.b).iterator();
            while (it.hasNext()) {
                getIMHandlerCenter().loadMember((String) it.next());
            }
            ((CopyOnWriteArraySet) this.b).clear();
        }
    }

    public LoadMemberDelayTaskWrapper(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.b = new CopyOnWriteArraySet();
    }

    @Override // com.bytedance.im.core.internal.task_manage.delay_task.base.AbsDelayTaskWrapper
    public final void h3(String str) {
        String str2 = str;
        if (!TextUtils.isEmpty(str2)) {
            ((CopyOnWriteArraySet) this.b).add(str2);
        }
    }
}
