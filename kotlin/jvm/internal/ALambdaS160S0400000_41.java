package kotlin.jvm.internal;

import X.C20329214Zr;
import X.C20332614aP;
import X.C20334314ag;
import X.C20334714ak;
import X.C20334814al;
import X.C20405914mE;
import X.InterfaceC20413314nQ;
import Y.ARunnableS38S0400000_41;
import android.content.ContentValues;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.customer_box.db.dao.CSBConversationDao;
import com.bytedance.im.core.customer_box.db.dao.CSBMsgDao;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.PreAsyncInfo;
import com.bytedance.im.core.model.conversation.ConversationSyncModel;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.model.csbbox.CSBMessageModel;
import com.bytedance.im.core.proto.MuteBadgeCountInfo;
import com.bytedance.im.core.proto.MuteReadBadgeCountInfo;
import com.bytedance.im.core.search.SearchUtils;
import com.bytedance.im.core.search.split.FtsSplitSearchMsgBizDao;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.v4.presistence.AppDatabaseV4;
import com.bytedance.sync.v4.presistence.DBServiceImplV4;
import com.ss.android.ugc.aweme.follow.util.FollowNoticeHandler;
import com.ss.android.ugc.aweme.notice.api.bean.FollowTabNoticeEvent;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS160S0400000_41;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes37.dex */
public class ALambdaS160S0400000_41 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S0400000_41(ConversationSyncModel conversationSyncModel, Ref.LongRef longRef, PreAsyncInfo preAsyncInfo, Ref.IntRef intRef, int i) {
        super(0);
        this.$t = i;
        this.l3 = conversationSyncModel;
        this.l0 = longRef;
        this.l1 = preAsyncInfo;
        this.l2 = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS160S0400000_41 aLambdaS160S0400000_41) {
        FollowNoticeHandler followNoticeHandler = (FollowNoticeHandler) aLambdaS160S0400000_41.l3;
        Message message = (Message) aLambdaS160S0400000_41.l1;
        NoticeList noticeList = (NoticeList) aLambdaS160S0400000_41.l2;
        FollowTabNoticeEvent followTabNoticeEvent = (FollowTabNoticeEvent) aLambdaS160S0400000_41.l0;
        followNoticeHandler.getClass();
        FollowNoticeHandler.LIZLLL(message, noticeList, followTabNoticeEvent);
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS160S0400000_41 aLambdaS160S0400000_41) {
        FollowNoticeHandler followNoticeHandler = (FollowNoticeHandler) aLambdaS160S0400000_41.l3;
        Message message = (Message) aLambdaS160S0400000_41.l1;
        NoticeList noticeList = (NoticeList) aLambdaS160S0400000_41.l2;
        FollowTabNoticeEvent followTabNoticeEvent = (FollowTabNoticeEvent) aLambdaS160S0400000_41.l0;
        followNoticeHandler.getClass();
        FollowNoticeHandler.LIZLLL(message, noticeList, followTabNoticeEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS160S0400000_41 aLambdaS160S0400000_41) {
        return Boolean.valueOf(((IMSdkContext) aLambdaS160S0400000_41.l0).LJIIIZ().LJIILLIIL().insertOrUpdateKV(((Conversation) aLambdaS160S0400000_41.l2).getConversationId(), (String) ((Ref.ObjectRef) aLambdaS160S0400000_41.l3).element, ((MuteBadgeCountInfo) aLambdaS160S0400000_41.l1).badge_count.toString()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS160S0400000_41 aLambdaS160S0400000_41) {
        return Boolean.valueOf(((IMSdkContext) aLambdaS160S0400000_41.l0).LJIIIZ().LJIILLIIL().insertOrUpdateKV(((Conversation) aLambdaS160S0400000_41.l2).getConversationId(), (String) ((Ref.ObjectRef) aLambdaS160S0400000_41.l3).element, ((MuteReadBadgeCountInfo) aLambdaS160S0400000_41.l1).read_badge_count.toString()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS160S0400000_41 aLambdaS160S0400000_41) {
        ((DBServiceImplV4) aLambdaS160S0400000_41.l3).LJLJJLL().runInTransaction(new ARunnableS38S0400000_41((DBServiceImplV4) aLambdaS160S0400000_41.l3, (List) aLambdaS160S0400000_41.l0, (List) aLambdaS160S0400000_41.l2, (List) aLambdaS160S0400000_41.l1, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS160S0400000_41 aLambdaS160S0400000_41) {
        try {
            AppDatabaseV4 appDatabaseV4LJLJJLL = ((DBServiceImplV4) aLambdaS160S0400000_41.l3).LJLJJLL();
            final List list = (List) aLambdaS160S0400000_41.l2;
            final DBServiceImplV4 dBServiceImplV4 = (DBServiceImplV4) aLambdaS160S0400000_41.l3;
            final List list2 = (List) aLambdaS160S0400000_41.l0;
            final C20334314ag c20334314ag = (C20334314ag) aLambdaS160S0400000_41.l1;
            return (Boolean) appDatabaseV4LJLJJLL.runInTransaction(new Callable() { // from class: X.14b6
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return ALambdaS160S0400000_41.m3124lambda$semisugar$invoke$lambda0$0$1(list, dBServiceImplV4, list2, c20334314ag);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.v4.presistence.DBServiceImplV4$updateUploadCursorAndDelete$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C20329214Zr.LIZJ().ensureNotReachHere(e, "execute sql failed when updateUploadCursor");
            C20332614aP.LIZIZ(Intrinsics.stringPlus(((DBServiceImplV4) aLambdaS160S0400000_41.l3).b, Log.getStackTraceString(e)));
            return Boolean.FALSE;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS160S0400000_41 aLambdaS160S0400000_41) {
        boolean z;
        List<CSBMessageModel> list = (List) aLambdaS160S0400000_41.l2;
        CSBMsgDao cSBMsgDao = (CSBMsgDao) aLambdaS160S0400000_41.l3;
        ContentValues contentValues = (ContentValues) aLambdaS160S0400000_41.l1;
        BusinessBoxType businessBoxType = (BusinessBoxType) aLambdaS160S0400000_41.l0;
        for (CSBMessageModel cSBMessageModel : list) {
            cSBMsgDao.getClass();
            contentValues.put(CSBMsgDao.DBCSBMsgColumn.COLUMN_CONVERSATION_ID.getKey(), cSBMessageModel.LIZJ);
            contentValues.put(CSBMsgDao.DBCSBMsgColumn.COLUMN_SERVER_ID.getKey(), Long.valueOf(cSBMessageModel.LIZIZ));
            contentValues.put(CSBMsgDao.DBCSBMsgColumn.COLUMN_INDEX.getKey(), Long.valueOf(cSBMessageModel.LIZ));
            contentValues.put(CSBMsgDao.DBCSBMsgColumn.COLUMN_CREATE_TIME.getKey(), Long.valueOf(cSBMessageModel.LIZLLL));
            contentValues.put(CSBMsgDao.DBCSBMsgColumn.COLUMN_CONTENT.getKey(), cSBMessageModel.LJ);
            contentValues.put(CSBMsgDao.DBCSBMsgColumn.COLUMN_BUSINESS_ID.getKey(), Integer.valueOf(businessBoxType.LIZ));
            contentValues.put(CSBMsgDao.DBCSBMsgColumn.COLUMN_INBOX_TYPE.getKey(), Integer.valueOf(businessBoxType.LIZIZ));
            Map<String, String> map = cSBMessageModel.LJFF;
            if (map != null && !map.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    contentValues.put(CSBMsgDao.DBCSBMsgColumn.COLUMN_EXT.getKey(), GsonUtil.convertMap(cSBMessageModel.LJFF));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.customer_box.db.da.CSBMsgDao", "buildValues", "java/lang/Exception", ProfileManager.VERSION);
                    InterfaceC20413314nQ cSBBoxBridge = cSBMsgDao.getBridge().getCSBBoxBridge();
                    if (cSBBoxBridge != null) {
                        C20405914mE.LIZIZ(cSBBoxBridge, "csb msg ext to json error", e, 4);
                    }
                }
            }
            cSBMsgDao.h3().z3("csb_msg", contentValues, null);
            contentValues.clear();
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS160S0400000_41 aLambdaS160S0400000_41) throws JSONException {
        if (((ConversationSyncModel) aLambdaS160S0400000_41.l3).h) {
            ((Ref.LongRef) aLambdaS160S0400000_41.l0).element = System.currentTimeMillis() - ((ConversationSyncModel) aLambdaS160S0400000_41.l3).getIMClient().getBridge().getHostUtils().getColdBootTs();
            ((ConversationSyncModel) aLambdaS160S0400000_41.l3).h = false;
        }
        ConversationSyncModel.ConversationListResult conversationListResultL3 = ((ConversationSyncModel) aLambdaS160S0400000_41.l3).l3((PreAsyncInfo) aLambdaS160S0400000_41.l1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((Ref.IntRef) aLambdaS160S0400000_41.l2).element = ((ConversationSyncModel) aLambdaS160S0400000_41.l3).getIMClient().getBridge().getHostUtils().getMemorySize((Serializable) CollectionsKt___CollectionsKt.getOrNull(conversationListResultL3.LIZ, 0));
        ((ConversationSyncModel) aLambdaS160S0400000_41.l3).logI(ImsdkModuleTag.SESSION_LIST, "ConversationSyncModel_preAsync callback", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(((PreAsyncInfo) aLambdaS160S0400000_41.l1).LIZLLL.LIZ)), TuplesKt.to("perConversationSize", Integer.valueOf(((Ref.IntRef) aLambdaS160S0400000_41.l2).element)), TuplesKt.to("cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis))));
        return conversationListResultL3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS160S0400000_41 aLambdaS160S0400000_41) {
        InterfaceC20413314nQ cSBBoxBridge;
        Long lValueOf;
        List<CSBConversationModel> list = (List) aLambdaS160S0400000_41.l2;
        ContentValues contentValues = (ContentValues) aLambdaS160S0400000_41.l1;
        BusinessBoxType businessBoxType = (BusinessBoxType) aLambdaS160S0400000_41.l0;
        CSBConversationDao cSBConversationDao = (CSBConversationDao) aLambdaS160S0400000_41.l3;
        for (CSBConversationModel cSBConversationModel : list) {
            contentValues.put(CSBConversationDao.DBCSBConversationColumn.COLUMN_BUSINESS_ID.getKey(), Integer.valueOf(businessBoxType.LIZ));
            contentValues.put(CSBConversationDao.DBCSBConversationColumn.COLUMN_INBOX_TYPE.getKey(), Integer.valueOf(businessBoxType.LIZIZ));
            contentValues.put(CSBConversationDao.DBCSBConversationColumn.COLUMN_CONVERSATION_ID.getKey(), cSBConversationModel.LIZ);
            contentValues.put(CSBConversationDao.DBCSBConversationColumn.COLUMN_CONVERSATION_SHORT_ID.getKey(), Long.valueOf(cSBConversationModel.LIZJ));
            contentValues.put(CSBConversationDao.DBCSBConversationColumn.COLUMN_TYPE.getKey(), Integer.valueOf(cSBConversationModel.LIZIZ));
            contentValues.put(CSBConversationDao.DBCSBConversationColumn.COLUMN_BADGE_COUNT.getKey(), Integer.valueOf(cSBConversationModel.LIZLLL));
            contentValues.put(CSBConversationDao.DBCSBConversationColumn.COLUMN_READ_BADGE_COUNT.getKey(), Integer.valueOf(cSBConversationModel.LJ));
            contentValues.put(CSBConversationDao.DBCSBConversationColumn.COLUMN_IMPORTANT_BADGE_COUNT.getKey(), Integer.valueOf(cSBConversationModel.LJFF));
            contentValues.put(CSBConversationDao.DBCSBConversationColumn.COLUMN_READ_IMPORTANT_BADGE_COUNT.getKey(), Integer.valueOf(cSBConversationModel.LJI));
            contentValues.put(CSBConversationDao.DBCSBConversationColumn.COLUMN_SORT_ORDER.getKey(), Long.valueOf(cSBConversationModel.LJIIJ));
            contentValues.put(CSBConversationDao.DBCSBConversationColumn.COLUMN_MIN_INDEX.getKey(), Long.valueOf(cSBConversationModel.LJII));
            if (cSBConversationModel.LJIIJJI != null) {
                String key = CSBConversationDao.DBCSBConversationColumn.COLUMN_LAST_MSG_SERVER_ID.getKey();
                CSBMessageModel cSBMessageModel = cSBConversationModel.LJIIJJI;
                if (cSBMessageModel != null) {
                    lValueOf = Long.valueOf(cSBMessageModel.LIZIZ);
                } else {
                    lValueOf = null;
                }
                contentValues.put(key, lValueOf);
            }
            contentValues.put(CSBConversationDao.DBCSBConversationColumn.COLUMN_COUNT_STATUS.getKey(), Integer.valueOf(cSBConversationModel.LJIIIIZZ));
            contentValues.put(CSBConversationDao.DBCSBConversationColumn.COLUMN_STATUS.getKey(), Integer.valueOf(cSBConversationModel.LJIIIZ));
            Map<String, String> map = cSBConversationModel.LJIIL;
            if (map != null && !map.isEmpty()) {
                contentValues.put(CSBConversationDao.DBCSBConversationColumn.COLUMN_EXT.getKey(), GsonUtil.convertMap(cSBConversationModel.LJIIL));
            }
            long jZ3 = cSBConversationDao.h3().z3("csb_conversation", contentValues, null);
            if (jZ3 <= 0 && (cSBBoxBridge = cSBConversationDao.getBridge().getCSBBoxBridge()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insertOrUpdateCSBConversations failed ");
                sb.append(jZ3);
                C20405914mE.LIZIZ(cSBBoxBridge, StringBuilderCache.release(sb), null, 6);
            }
            contentValues.clear();
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS160S0400000_41 aLambdaS160S0400000_41) {
        Pair<String, Integer> pair;
        for (com.bytedance.im.core.model.Message message : (List) aLambdaS160S0400000_41.l1) {
            Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS160S0400000_41.l2;
            FtsSplitSearchMsgBizDao ftsSplitSearchMsgBizDao = (FtsSplitSearchMsgBizDao) aLambdaS160S0400000_41.l3;
            ContentValues contentValues = (ContentValues) aLambdaS160S0400000_41.l0;
            ftsSplitSearchMsgBizDao.getClass();
            boolean zH3 = false;
            if (!message.isDeleted() && !message.isRecalled() && message.getSvrStatus() != 1) {
                SearchUtils searchUtils = ftsSplitSearchMsgBizDao.getSearchUtils();
                if (searchUtils.getIMClient().getBridge().getSearchBridge() != null) {
                    pair = searchUtils.getIMClient().getBridge().getSearchBridge().LIZ(message);
                } else {
                    pair = new Pair<>(null, 0);
                }
                String str = (String) pair.first;
                Integer num = (Integer) pair.second;
                if (str != null && str.length() != 0) {
                    contentValues.clear();
                    contentValues.put("rowid", Long.valueOf(message.getRowId()));
                    contentValues.put(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_MSG_UUID.getKey(), message.getUuid());
                    contentValues.put(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_CONVERSATION_ID.getKey(), message.getConversationId());
                    contentValues.put(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_CREATED_TIME.getKey(), Long.valueOf(message.getCreatedAt()));
                    contentValues.put(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_SEARCH_CONTENT.getKey(), str);
                    contentValues.put(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_ORDER_INDEX.getKey(), Long.valueOf(message.getOrderIndex()));
                    contentValues.put(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_TYPE.getKey(), Integer.valueOf(message.getMsgType()));
                    contentValues.put(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_AWEME_TYPE.getKey(), num);
                    try {
                        ftsSplitSearchMsgBizDao.g3().z3("fts_search_msg_biz", contentValues, null);
                        zH3 = true;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.sea.spl15.FtsSplitSearchMsgBizDao", "processSingleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                        ftsSplitSearchMsgBizDao.loge("processSingleMessageFts", th);
                    }
                } else {
                    zH3 = ftsSplitSearchMsgBizDao.h3(message.getUuid());
                }
            } else {
                zH3 = ftsSplitSearchMsgBizDao.h3(message.getUuid());
            }
            booleanRef.element = zH3;
            if (!((Ref.BooleanRef) aLambdaS160S0400000_41.l2).element) {
                break;
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$0, reason: not valid java name */
    public static void m3123lambda$semisugar$invoke$lambda0$0$0(DBServiceImplV4 this$0, List businesses, List syncCursors, List pendingDelete) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(businesses, "$businesses");
        Intrinsics.checkNotNullParameter(syncCursors, "$syncCursors");
        Intrinsics.checkNotNullParameter(pendingDelete, "$pendingDelete");
        this$0.LJJJIL().LIZLLL(businesses);
        this$0.LJJJIL().LJI(syncCursors);
        this$0.LJJJIL().LIZJ(pendingDelete);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
    /* renamed from: lambda$semisugar$invoke$lambda-0$0$1, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Boolean m3124lambda$semisugar$invoke$lambda0$0$1(java.util.List r5, com.bytedance.sync.v4.presistence.DBServiceImplV4 r6, java.util.List r7, X.C20334314ag r8) {
        /*
            java.lang.String r0 = "$undistributedUploads"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "$pendingDeleteList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "$syncCursor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r5.isEmpty()
            r4 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L57
            X.14b9 r0 = r6.LJLJLLL()
            int r0 = r0.update(r5)
            if (r0 <= 0) goto L57
            r1 = 1
        L28:
            boolean r0 = r7.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L52
            X.14b9 r0 = r6.LJLJLLL()
            int r0 = r0.LJIIIIZZ(r7)
            if (r0 <= 0) goto L55
        L3a:
            X.14b8 r3 = r6.LJJJIL()
            java.lang.String r2 = r8.LIZ
            java.lang.String r0 = "syncCursor.syncId"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            long r0 = r8.LJI
            int r0 = r3.LIZ(r0, r2)
            if (r0 <= 0) goto L55
        L4d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L52:
            if (r1 == 0) goto L55
            goto L3a
        L55:
            r4 = 0
            goto L4d
        L57:
            r1 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS160S0400000_41.m3124lambda$semisugar$invoke$lambda0$0$1(java.util.List, com.bytedance.sync.v4.presistence.DBServiceImplV4, java.util.List, X.14ag):java.lang.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS160S0400000_41(IMSdkContext iMSdkContext, IMSdkContext iMSdkContext2, Conversation conversation, Ref.ObjectRef<String> objectRef, MuteReadBadgeCountInfo muteReadBadgeCountInfo) {
        super(0);
        this.$t = muteReadBadgeCountInfo;
        this.l0 = iMSdkContext;
        this.l2 = iMSdkContext2;
        this.l3 = conversation;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS160S0400000_41(List list, List<com.bytedance.im.core.model.Message> list2, Ref.BooleanRef booleanRef, FtsSplitSearchMsgBizDao ftsSplitSearchMsgBizDao, ContentValues contentValues) {
        super(0);
        this.$t = contentValues;
        this.l1 = list;
        this.l2 = list2;
        this.l3 = booleanRef;
        this.l0 = ftsSplitSearchMsgBizDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS160S0400000_41(IMSdkContext iMSdkContext, IMSdkContext iMSdkContext2, Conversation conversation, Ref.ObjectRef<String> objectRef, MuteBadgeCountInfo muteBadgeCountInfo) {
        super(0);
        this.$t = muteBadgeCountInfo;
        this.l0 = iMSdkContext;
        this.l2 = iMSdkContext2;
        this.l3 = conversation;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS160S0400000_41(DBServiceImplV4 dBServiceImplV4, DBServiceImplV4 dBServiceImplV42, List<? extends C20334814al> list, List<C20334314ag> list2, List<String> list3) {
        super(0);
        this.$t = list3;
        this.l3 = dBServiceImplV4;
        this.l0 = dBServiceImplV42;
        this.l2 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS160S0400000_41(FollowNoticeHandler followNoticeHandler, Message message, NoticeList noticeList, FollowTabNoticeEvent followTabNoticeEvent, int i) {
        super(0);
        this.$t = i;
        this.l3 = followNoticeHandler;
        this.l1 = message;
        this.l2 = noticeList;
        this.l0 = followTabNoticeEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS160S0400000_41(List list, List<CSBMessageModel> list2, CSBMsgDao cSBMsgDao, ContentValues contentValues, BusinessBoxType businessBoxType) {
        super(0);
        this.$t = businessBoxType;
        this.l2 = list;
        this.l3 = list2;
        this.l1 = cSBMsgDao;
        this.l0 = contentValues;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS160S0400000_41(DBServiceImplV4 dBServiceImplV4, DBServiceImplV4 dBServiceImplV42, List<? extends C20334714ak> list, List<? extends C20334714ak> list2, C20334314ag c20334314ag) {
        super(0);
        this.$t = c20334314ag;
        this.l3 = dBServiceImplV4;
        this.l2 = dBServiceImplV42;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS160S0400000_41(List list, List<CSBConversationModel> list2, ContentValues contentValues, BusinessBoxType businessBoxType, CSBConversationDao cSBConversationDao) {
        super(0);
        this.$t = cSBConversationDao;
        this.l2 = list;
        this.l1 = list2;
        this.l0 = contentValues;
        this.l3 = businessBoxType;
    }
}
