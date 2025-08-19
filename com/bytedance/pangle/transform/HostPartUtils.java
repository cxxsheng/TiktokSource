package com.bytedance.pangle.transform;

import androidx.fragment.app.FragmentActivity;

/* loaded from: classes48.dex */
public class HostPartUtils {
    public Class fragmentActivityClazz;

    public static class a {
        public static final HostPartUtils a = new HostPartUtils();
    }

    public HostPartUtils() {
        try {
            this.fragmentActivityClazz = FragmentActivity.class;
        } catch (Throwable unused) {
        }
    }

    public static final Class getFragmentActivityClass() {
        return a.a.fragmentActivityClazz;
    }

    public static FragmentActivity getFragmentActivity(Object obj, String str) {
        return (FragmentActivity) ZeusTransformUtils._getActivity(obj, str);
    }
}
