package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi;

import X.C20435414qz;
import X.InterfaceC20412614nJ;
import android.util.SparseArray;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.client.mi.IMSdkClientCreator;
import com.bytedance.im.core.dependency.ICmdToPathMapService;
import com.bytedance.im.core.dependency.IDaoProxyImplClassService;
import com.bytedance.im.core.dependency.IIMSdkDBHelper;
import com.bytedance.im.core.dependency.IStaticDependency;
import com.bytedance.im.core.dependency.IUtilsProxyImplClassService;
import com.bytedance.im.core.dependency.dao.IIMAttachmentDao;
import com.bytedance.im.core.dependency.dao.IIMConversationCoreDao;
import com.bytedance.im.core.dependency.dao.IIMConversationDao;
import com.bytedance.im.core.dependency.dao.IIMConversationKvDao;
import com.bytedance.im.core.dependency.dao.IIMConversationMemberDao;
import com.bytedance.im.core.dependency.dao.IIMConversationMemberReadDao;
import com.bytedance.im.core.dependency.dao.IIMConversationSettingDao;
import com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao;
import com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao;
import com.bytedance.im.core.dependency.dao.IIMMentionDao;
import com.bytedance.im.core.dependency.dao.IIMMsgDao;
import com.bytedance.im.core.dependency.dao.IIMMsgKvDao;
import com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao;
import com.bytedance.im.core.dependency.dao.IIMShareMergeListDao;
import com.bytedance.im.core.init.InitConfig;
import com.bytedance.im.core.internal.utils.IGsonDepend;
import com.bytedance.im.core.mi.IMSdkClient;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.IMCMD;
import com.google.gson.Gson;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMAttachmentDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationMemberDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationMemberReadDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationSubInfoDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationUnreadCountDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMMsgDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMMsgKvDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMMsgPropertyDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMShareMergeListDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.gson.GsonUtils;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal.IMProxyClientImpl;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ProxyClientCreator {
    public static final ProxyClientCreator INSTANCE = new ProxyClientCreator();
    public static boolean tempDisablePullByType;

    public static boolean LIZ() {
        return tempDisablePullByType;
    }

    public final void setTempDisablePullByType(boolean z) {
        tempDisablePullByType = z;
    }

    public static IMProxyClient create$default(ProxyClientCreator proxyClientCreator, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        proxyClientCreator.getClass();
        if (z) {
            IMSdkClientCreator.injectStaticDependency(new IStaticDependency() { // from class: X.02NP
                @Override // com.bytedance.im.core.dependency.IStaticDependency
                public final IGsonDepend getGsonDependency() {
                    return new IGsonDepend() { // from class: X.02NO
                        @Override // com.bytedance.im.core.internal.utils.IGsonDepend
                        public final Gson getGson() {
                            return GsonUtils.INSTANCE.getGsonInstance();
                        }
                    };
                }
            });
        }
        InitConfig.Builder builder = new InitConfig.Builder(InitConfig.Bid.PIGEON);
        builder.setDaoProxyImplClassService(new IDaoProxyImplClassService() { // from class: X.14tA
            @Override // com.bytedance.im.core.dependency.IDaoProxyImplClassService
            public final C20449014tB LIZ(IMSdkContext sdkContext) {
                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                return new C20449014tB(sdkContext);
            }

            @Override // com.bytedance.im.core.dependency.IDaoProxyImplClassService
            public final IIMAttachmentDao getIMAttachmentDaoProxyClass(IIMSdkClientInternal sdkContext) {
                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                return new IMAttachmentDao(sdkContext);
            }

            @Override // com.bytedance.im.core.dependency.IDaoProxyImplClassService
            public final IIMConversationCoreDao getIMConversationCoreDaoProxyClass(IIMSdkClientInternal sdkContext) {
                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                return new C20448114t2(sdkContext);
            }

            @Override // com.bytedance.im.core.dependency.IDaoProxyImplClassService
            public final IIMConversationDao getIMConversationDaoProxyClass(IIMSdkClientInternal sdkContext) {
                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                return new IMConversationDao(sdkContext);
            }

            @Override // com.bytedance.im.core.dependency.IDaoProxyImplClassService
            public final IIMConversationKvDao getIMConversationKvDaoProxyClass(IIMSdkClientInternal sdkContext) {
                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                return new C20449314tE(sdkContext);
            }

            @Override // com.bytedance.im.core.dependency.IDaoProxyImplClassService
            public final IIMConversationMemberDao getIMConversationMemberDaoProxyClass(IIMSdkClientInternal sdkContext) {
                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                return new IMConversationMemberDao(sdkContext);
            }

            @Override // com.bytedance.im.core.dependency.IDaoProxyImplClassService
            public final IIMConversationMemberReadDao getIMConversationMemberReadDaoProxyClass(IIMSdkClientInternal sdkContext) {
                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                return new IMConversationMemberReadDao(sdkContext);
            }

            @Override // com.bytedance.im.core.dependency.IDaoProxyImplClassService
            public final IIMConversationSettingDao getIMConversationSettingDaoProxyClass(IIMSdkClientInternal sdkContext) {
                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                return new C20448014t1(sdkContext);
            }

            @Override // com.bytedance.im.core.dependency.IDaoProxyImplClassService
            public final IIMConversationSubInfoDao getIMConversationSubInfoDaoProxyClass(IIMSdkClientInternal sdkContext) {
                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                return new IMConversationSubInfoDao(sdkContext);
            }

            @Override // com.bytedance.im.core.dependency.IDaoProxyImplClassService
            public final IIMConversationUnreadCountDao getIMConversationUnreadCountDaoProxyClass(IIMSdkClientInternal sdkContext) {
                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                return new IMConversationUnreadCountDao(sdkContext);
            }

            @Override // com.bytedance.im.core.dependency.IDaoProxyImplClassService
            public final IIMMentionDao getIMMentionDaoProxyClass(IIMSdkClientInternal sdkContext) {
                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                return new C20449114tC(sdkContext);
            }

            @Override // com.bytedance.im.core.dependency.IDaoProxyImplClassService
            public final IIMMsgDao getIMMsgDaoProxyClass(IIMSdkClientInternal sdkContext) {
                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                return new IMMsgDao(sdkContext);
            }

            @Override // com.bytedance.im.core.dependency.IDaoProxyImplClassService
            public final IIMMsgKvDao getIMMsgKvDaoProxyClass(IIMSdkClientInternal sdkContext) {
                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                return new IMMsgKvDao(sdkContext);
            }

            @Override // com.bytedance.im.core.dependency.IDaoProxyImplClassService
            public final IIMMsgPropertyDao getIMMsgPropertyDaoProxyClass(IIMSdkClientInternal sdkContext) {
                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                return new IMMsgPropertyDao(sdkContext);
            }

            @Override // com.bytedance.im.core.dependency.IDaoProxyImplClassService
            public final IIMShareMergeListDao getIMShareMergeListDaoProxyClass(IIMSdkClientInternal sdkContext) {
                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                return new IMShareMergeListDao(sdkContext);
            }
        });
        builder.setUtilsProxyImplClassService(new IUtilsProxyImplClassService() { // from class: X.14rH
            @Override // com.bytedance.im.core.dependency.IUtilsProxyImplClassService
            public final IIMSdkDBHelper getIMDBHelperProxyClass(IIMSdkClientInternal sdkContext) {
                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                return new C20448814t9(sdkContext);
            }
        });
        builder.LJI = new InterfaceC20412614nJ() { // from class: X.01He
            public static final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("im_sdk_fix_check_msg_override_settings");

            @Override // X.InterfaceC20412614nJ
            public final String getStringValue() {
                if (!LIZ.contains("im_un_read_group_owner_msg_fallback_setting")) {
                    return "";
                }
                String stringValue = SettingsManager.getInstance().getStringValue("im_un_read_group_owner_msg_fallback_setting", "");
                Intrinsics.checkNotNull(stringValue);
                return stringValue;
            }

            @Override // X.InterfaceC20412614nJ
            public final double LIZIZ(double d) {
                if (LIZ.contains("im_pull_user_msg_sampling")) {
                    return SettingsManager.getInstance().getDoubleValue("im_pull_user_msg_sampling", d);
                }
                return d;
            }

            @Override // X.InterfaceC20412614nJ
            public final long LIZ(long j, String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (LIZ.contains(key)) {
                    return SettingsManager.getInstance().getLongValue(key, j);
                }
                return j;
            }

            @Override // X.InterfaceC20412614nJ
            public final int LIZJ(int i2, String key, boolean z2) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (LIZ.contains(key)) {
                    if (z2) {
                        return SettingsManager.getInstance().getIntValue(key, i2);
                    }
                    return ABManager.getInstance().getIntValue(true, key, 1, i2);
                }
                return i2;
            }

            @Override // X.InterfaceC20412614nJ
            public final boolean getBooleanValue(String key, boolean z2, boolean z3) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (LIZ.contains(key)) {
                    if (z3) {
                        return SettingsManager.getInstance().getBooleanValue(key, z2);
                    }
                    return ABManager.getInstance().getBooleanValue(true, key, 1, z2);
                }
                return z2;
            }

            @Override // X.InterfaceC20412614nJ
            public final Object getValue(String key, Object obj2, boolean z2) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (LIZ.contains(key)) {
                    if (z2) {
                        SettingsManager settingsManager = SettingsManager.getInstance();
                        Intrinsics.checkNotNull(obj2);
                        return settingsManager.getValue(key, obj2.getClass());
                    }
                    ABManager aBManager = ABManager.getInstance();
                    Intrinsics.checkNotNull(obj2);
                    return aBManager.getValue(true, key, 1, obj2.getClass());
                }
                return obj2;
            }
        };
        builder.setICmdToPathMapService(new ICmdToPathMapService() { // from class: X.14kX
            @Override // com.bytedance.im.core.dependency.ICmdToPathMapService
            public final SparseArray<String> getCmdToPathMap() {
                SparseArray<String> sparseArray = new SparseArray<>();
                sparseArray.put(IMCMD.GET_SUB_CONVERSATION_LIST.getValue(), "v1/conversation/get_sub_conversation_list");
                sparseArray.put(IMCMD.GET_SUB_CONVERSATION.getValue(), "v1/conversation/get_sub_conversation");
                sparseArray.put(IMCMD.CREATE_SUB_CONVERSATION.getValue(), "v1/conversation/create_sub_conversation");
                sparseArray.put(IMCMD.GET_USER_MESSAGE.getValue(), "v3/message/get_user_message");
                sparseArray.put(IMCMD.GET_MESSAGE_BY_INIT.getValue(), "v1/message/get_message_by_init");
                sparseArray.put(IMCMD.GET_OPEN_CONV.getValue(), "v1/message/get_open_convs");
                return sparseArray;
            }
        });
        builder.setIsDebugOrLocalTest(false);
        IMSdkClient iMSdkClient = new IMSdkClient(builder.build());
        return new IMProxyClientImpl(iMSdkClient, new C20435414qz(iMSdkClient));
    }
}
