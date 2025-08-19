package com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder;

import X.C1677180tdZ;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

/* loaded from: classes28.dex */
public final class BulletHolderManager {
    public static boolean LIZJ;
    public static final BulletHolderManager LIZ = new BulletHolderManager();
    public static final Map<Integer, C1677180tdZ> LIZIZ = new LinkedHashMap();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((BulletHolderManager$skipList$2) new Function0<List<String>>() { // from class: com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager$skipList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<String> invoke() {
            return new ArrayList();
        }
    });

    public static boolean LIZ() {
        if (ComplianceServiceProvider.businessService().isGuestMode() || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZIZ(Aweme aweme) {
        String disableCommentHint;
        FeedEventCardInfo feedEventCardInfo;
        FeedEventCardClientData feedEventCardClientData;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedEventCardClientData = feedEventCardInfo.clientData) != null) {
            disableCommentHint = feedEventCardClientData.getDisableCommentHint();
        } else {
            disableCommentHint = null;
        }
        return !TextUtils.isEmpty(disableCommentHint);
    }

    @JvmStatic
    public static final boolean LIZJ(Aweme aweme) {
        FeedEventCardInfo feedEventCardInfo;
        FeedEventCardClientData feedEventCardClientData;
        if (aweme == null || (feedEventCardInfo = aweme.feedEventCardInfo) == null || (feedEventCardClientData = feedEventCardInfo.clientData) == null || !feedEventCardClientData.getDisableLoopVideo()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final int LIZLLL(Aweme aweme) {
        FeedEventCardInfo feedEventCardInfo;
        FeedEventCardClientData feedEventCardClientData;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedEventCardClientData = feedEventCardInfo.clientData) != null) {
            return feedEventCardClientData.getContainerType();
        }
        IBulletHolderProviderFactory iBulletHolderProviderFactoryLJI = LJI(aweme);
        if (iBulletHolderProviderFactoryLJI != null) {
            return iBulletHolderProviderFactoryLJI.LIZJ(aweme);
        }
        return 0;
    }

    @JvmStatic
    public static final String LJFF(Aweme aweme) {
        FeedEventCardInfo feedEventCardInfo;
        FeedEventCardClientData feedEventCardClientData;
        String disableCommentHint;
        if (aweme == null || (feedEventCardInfo = aweme.feedEventCardInfo) == null || (feedEventCardClientData = feedEventCardInfo.clientData) == null || (disableCommentHint = feedEventCardClientData.getDisableCommentHint()) == null) {
            return "";
        }
        return disableCommentHint;
    }

    public static String LJ(Aweme aweme) {
        FeedEventCardInfo feedEventCardInfo;
        String str;
        JsonElement jsonElement;
        String asString;
        String str2 = null;
        if (aweme != null) {
            feedEventCardInfo = aweme.feedEventCardInfo;
            if (feedEventCardInfo != null) {
                str2 = feedEventCardInfo.settingKey;
            }
        } else {
            feedEventCardInfo = null;
        }
        Object valueByKey = ConfigCenter.getInstance().getValueByKey(str2, false);
        if (!(valueByKey instanceof JsonPrimitive) || (jsonElement = (JsonElement) valueByKey) == null || (asString = jsonElement.getAsString()) == null || asString.length() == 0) {
            if (feedEventCardInfo == null || (str = feedEventCardInfo.schema) == null) {
                return "";
            }
            return str;
        }
        return asString;
    }

    @JvmStatic
    public static final IBulletHolderProviderFactory LJI(Aweme aweme) {
        IBulletHolderProviderFactory iBulletHolderProviderFactory = null;
        if (aweme == null) {
            return null;
        }
        if (!LIZJ && LIZIZ.isEmpty()) {
            ServiceManager.get();
            Set<IBulletHolderProviderFactory> setCom_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_bulletviewholder_IBulletHolderProviderFactory = MonsterSingleTon.com_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_bulletviewholder_IBulletHolderProviderFactory(false);
            if (setCom_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_bulletviewholder_IBulletHolderProviderFactory != null) {
                for (IBulletHolderProviderFactory iBulletHolderProviderFactory2 : setCom_ss_android_ugc_aweme_feed_adapter_dynamicviewholder_bulletviewholder_IBulletHolderProviderFactory) {
                    Map<Integer, C1677180tdZ> map = LIZIZ;
                    Integer numValueOf = Integer.valueOf(iBulletHolderProviderFactory2.getAwemeType());
                    LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                    Object c1677180tdZ = linkedHashMap.get(numValueOf);
                    if (c1677180tdZ == null) {
                        c1677180tdZ = new C1677180tdZ();
                        linkedHashMap.put(numValueOf, c1677180tdZ);
                    }
                    ((C1677180tdZ) c1677180tdZ).LIZ(iBulletHolderProviderFactory2);
                }
            }
            LIZJ = true;
        }
        C1677180tdZ c1677180tdZ2 = (C1677180tdZ) ((LinkedHashMap) LIZIZ).get(Integer.valueOf(aweme.getAwemeType()));
        if (c1677180tdZ2 != null) {
            synchronized (c1677180tdZ2.LIZ) {
                Iterator<IBulletHolderProviderFactory> it = c1677180tdZ2.LIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    IBulletHolderProviderFactory next = it.next();
                    if (next.LJIIIIZZ(aweme)) {
                        iBulletHolderProviderFactory = next;
                        break;
                    }
                }
                iBulletHolderProviderFactory = iBulletHolderProviderFactory;
            }
        }
        return iBulletHolderProviderFactory;
    }

    public static boolean LJII(IBulletHolderProviderFactory iBulletHolderProviderFactory, Aweme aweme) {
        FeedEventCardClientData feedEventCardClientData;
        if (aweme == null) {
            return false;
        }
        if (iBulletHolderProviderFactory != null) {
            iBulletHolderProviderFactory.LJIILJJIL();
        }
        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
        if (feedEventCardInfo == null || (feedEventCardClientData = feedEventCardInfo.clientData) == null || !feedEventCardClientData.getShowActionArea()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x006e  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme r5, java.lang.String r6) {
        /*
            r4 = 0
            if (r5 != 0) goto L4
            return r4
        L4:
            com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory r1 = LJI(r5)
            com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager r0 = com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager.LIZ
            r0.getClass()
            boolean r0 = LJII(r1, r5)
            if (r0 == 0) goto L14
            return r4
        L14:
            if (r1 == 0) goto L1d
            boolean r0 = r1.LJII()
            if (r0 != 0) goto L1d
            return r4
        L1d:
            r3 = 1
            if (r1 == 0) goto L27
            boolean r0 = LIZ()
            if (r0 == 0) goto L27
            return r3
        L27:
            java.util.Set<java.lang.String> r0 = X.C1675600tb1.LIZ
            boolean r0 = X.C1675600tb1.LJI(r5)
            if (r0 == 0) goto L30
            return r4
        L30:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r5.feedEventCardInfo
            r2 = 0
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData r0 = r0.clientData
            if (r0 == 0) goto L54
            java.util.List r1 = r0.getCanShowCardPageList()
        L3d:
            if (r6 == 0) goto L56
            int r0 = r6.length()
            if (r0 == 0) goto L56
            if (r1 == 0) goto L56
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L56
            boolean r0 = r1.contains(r6)
            if (r0 != 0) goto L56
            return r4
        L54:
            r1 = r2
            goto L3d
        L56:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r5.feedEventCardInfo
            if (r0 == 0) goto L75
            java.lang.String r0 = r0.settingKey
        L5c:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L6e
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r5.feedEventCardInfo
            if (r0 == 0) goto L68
            java.lang.String r2 = r0.schema
        L68:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L77
        L6e:
            boolean r0 = LIZ()
            if (r0 == 0) goto L77
            return r3
        L75:
            r0 = r2
            goto L5c
        L77:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager.LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0085  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme r5, java.lang.String r6) {
        /*
            r4 = 0
            if (r5 != 0) goto L4
            return r4
        L4:
            com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager r0 = com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager.LIZ
            r0.getClass()
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r5.feedEventCardInfo
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L34
            com.ss.android.ugc.aweme.feed.model.AwemeActivity r0 = r5.getAwemeActivity()
            if (r0 == 0) goto L21
            java.lang.String r0 = r0.getActivityType()
            if (r0 == 0) goto L21
            int r0 = r0.length()
            if (r0 != 0) goto L34
        L21:
            com.ss.android.ugc.aweme.feed.model.AwemeActivity r0 = r5.getAwemeActivity()
            if (r0 == 0) goto L33
            java.lang.String r0 = r0.getActivityTag()
            if (r0 == 0) goto L33
            int r0 = r0.length()
            if (r0 != 0) goto L34
        L33:
            return r4
        L34:
            com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory r1 = LJI(r5)
            boolean r0 = LJII(r1, r5)
            if (r0 != 0) goto L3f
            return r4
        L3f:
            if (r1 == 0) goto L48
            boolean r0 = LIZ()
            if (r0 == 0) goto L48
            return r3
        L48:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r5.feedEventCardInfo
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData r0 = r0.clientData
            if (r0 == 0) goto L6b
            java.util.List r1 = r0.getCanShowCardPageList()
        L54:
            if (r6 == 0) goto L6d
            int r0 = r6.length()
            if (r0 == 0) goto L6d
            if (r1 == 0) goto L6d
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L6d
            boolean r0 = r1.contains(r6)
            if (r0 != 0) goto L6d
            return r4
        L6b:
            r1 = r2
            goto L54
        L6d:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r5.feedEventCardInfo
            if (r0 == 0) goto L8c
            java.lang.String r0 = r0.settingKey
        L73:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L85
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r5.feedEventCardInfo
            if (r0 == 0) goto L7f
            java.lang.String r2 = r0.schema
        L7f:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L8e
        L85:
            boolean r0 = LIZ()
            if (r0 == 0) goto L8e
            return r3
        L8c:
            r0 = r2
            goto L73
        L8e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager.LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):boolean");
    }

    public final synchronized void LJIIIIZZ(Boolean bool, String str, String str2) {
        if (str != null) {
            if (str.length() != 0 && str2 != null && str2.length() != 0) {
                if (bool == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                if (bool.booleanValue()) {
                    Lazy lazy = LIZLLL;
                    if (!((List) lazy.getValue()).contains(strRelease)) {
                        ((List) lazy.getValue()).add(strRelease);
                    }
                } else {
                    ((List) LIZLLL.getValue()).remove(strRelease);
                }
            }
        }
    }
}
