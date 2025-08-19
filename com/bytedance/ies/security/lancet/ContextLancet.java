package com.bytedance.ies.security.lancet;

import X.C017Q;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayDeque;
import java.util.Arrays;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes41.dex */
public class ContextLancet {
    public void startActivitySelf(Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
        } else {
            startActivityDelegate(intent, This.get(), "startActivitySelf1");
            Origin.callVoid();
        }
    }

    public void startActivitySelf(Intent intent, Bundle bundle) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
        } else {
            startActivityDelegate(intent, This.get(), "startActivitySelf2");
            Origin.callVoid();
        }
    }

    public static void startActivityDelegate(Intent intent, Object obj, String str) {
        String stringExtra;
        C017Q.LIZ.getClass();
        if (!C017Q.LIZ()) {
            return;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        String name = obj.getClass().getName();
        intent.putExtra("key_calling_context", name);
        if (obj instanceof Activity) {
            stringExtra = ((Activity) obj).getIntent().getStringExtra("key_calling_context");
        } else {
            stringExtra = null;
        }
        if (stringExtra != null) {
            arrayDeque.addAll(Arrays.asList(stringExtra.split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
            if (arrayDeque.size() >= 3) {
                arrayDeque.poll();
            }
        }
        arrayDeque.add(name);
        intent.putExtra("key_calling_context", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayDeque));
    }
}
