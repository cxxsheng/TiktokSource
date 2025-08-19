package com.bytedance.ies.bullet.service.base;

import android.net.Uri;

/* loaded from: classes26.dex */
public interface IRouterAbilityProvider {

    public static final class DefaultImpls {
        public static String getBulletTag(IRouterAbilityProvider iRouterAbilityProvider) {
            return null;
        }

        public static String getContainerId(IRouterAbilityProvider iRouterAbilityProvider) {
            return "";
        }

        public static Uri getSchema(IRouterAbilityProvider iRouterAbilityProvider) {
            return null;
        }
    }

    void close();

    String getBid();

    String getBulletTag();

    String getBundle();

    String getChannel();

    String getContainerId();

    Uri getSchema();
}
