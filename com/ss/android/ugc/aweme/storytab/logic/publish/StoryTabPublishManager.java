package com.ss.android.ugc.aweme.storytab.logic.publish;

import X.C0TDB;
import X.C1D01;
import X.C1D03;
import X.C1D04;
import X.C1D05;
import X.C1D06;
import X.C2253271D1e;
import X.C435401fx;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.performance.FriendsDailyStoryPermissionChange;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.storytab.exp.StoryTabSettings;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS97S1000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class StoryTabPublishManager {
    public static final PublishSubject<C1D06> LIZ;
    public static final PublishSubject<C1D05> LIZIZ;
    public static C1D03 LIZJ;
    public static Pair<String, Long> LIZLLL;

    public static C1D03 LIZ() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (!Intrinsics.areEqual(LIZJ.LIZ, curUserId)) {
            Intrinsics.checkNotNull(curUserId);
            LIZJ = new C1D03(curUserId);
        }
        return LIZJ;
    }

    public static List LIZIZ() {
        if (!LIZJ()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return LIZ().LIZIZ;
    }

    public static boolean LIZJ() {
        if (StoryTabSettings.LIZ().LJI() && C435401fx.LIZ()) {
            return true;
        }
        return false;
    }

    static {
        PublishSubject<C1D06> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZ = publishSubjectCreate;
        PublishSubject<C1D05> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        LIZIZ = publishSubjectCreate2;
        LIZJ = new C1D03("");
        LIZLLL = TuplesKt.to("", 0L);
    }

    public static boolean LIZLLL(PublishModel publishModel) {
        BaseShortVideoContext editModel;
        Integer numIsPermissionRefactor;
        if (publishModel == null || (editModel = publishModel.getEditModel()) == null || !editModel.getPublishModel().isFromShortCutPublish() || !Intrinsics.areEqual(editModel.getQuickStoryModel().is24Story(), Boolean.TRUE)) {
            return true;
        }
        if (FriendsDailyStoryPermissionChange.INSTANCE.isOpen() && (numIsPermissionRefactor = editModel.getQuickStoryModel().isPermissionRefactor()) != null && 1 == numIsPermissionRefactor.intValue()) {
            QuickStoryModel quickStoryModel = editModel.getQuickStoryModel();
            Intrinsics.checkNotNullExpressionValue(quickStoryModel, "getQuickStoryModel(...)");
            if (!C0TDB.LJII(quickStoryModel, C0TDB.LJIILIIL(editModel))) {
                return true;
            }
            return false;
        }
        return true ^ C0TDB.LJFF(editModel, null);
    }

    public static void LJ(final String publishId) {
        IExternalService orNull;
        boolean z;
        Object next;
        BaseShortVideoContext editModel;
        QuickStoryModel quickStoryModel;
        if (LIZJ() && (orNull = IExternalService.Companion.getOrNull()) != null) {
            boolean zAreEqual = false;
            if (publishId != null && publishId.length() != 0) {
                final C1D03 c1d03LIZ = LIZ();
                c1d03LIZ.getClass();
                Intrinsics.checkNotNullParameter(publishId, "publishId");
                List<C1D04> list = c1d03LIZ.LIZIZ;
                if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
                    z = false;
                } else {
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((C1D04) it.next()).LIZ, publishId)) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                }
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPublishSubmit ");
                    sb.append(publishId);
                    sb.append(" exist");
                    C2253271D1e.LJ("publish", StringBuilderCache.release(sb));
                    return;
                }
                PublishModel publishModel = orNull.publishService().getPublishModel(publishId);
                if (publishModel != null && (editModel = publishModel.getEditModel()) != null && (quickStoryModel = editModel.getQuickStoryModel()) != null) {
                    zAreEqual = Intrinsics.areEqual(quickStoryModel.is24Story(), Boolean.TRUE);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onPublishSubmit ");
                sb2.append(publishId);
                sb2.append(", story24:");
                sb2.append(zAreEqual);
                C2253271D1e.LJ("publish", StringBuilderCache.release(sb2));
                if (zAreEqual && publishModel != null) {
                    Iterator it2 = ((ArrayList) c1d03LIZ.LIZIZ).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(((C1D04) next).LIZ, publishId)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1D04 c1d04 = (C1D04) next;
                    if (c1d04 == null) {
                        c1d04 = new C1D04(publishModel, publishId);
                        c1d04.LIZLLL = System.currentTimeMillis();
                        ((ArrayList) c1d03LIZ.LIZIZ).add(c1d04);
                    }
                    LIZIZ.onNext(new C1D05(c1d04, true));
                    IAVPublishService iAVPublishServicePublishService = orNull.publishService();
                    StoryTabPublishCallback storyTabPublishCallback = new StoryTabPublishCallback(c1d04);
                    storyTabPublishCallback.setOnFinish(new Function2<Boolean, PublishModel, Unit>() { // from class: com.ss.android.ugc.aweme.storytab.logic.publish.StoryTabPublishManager$onPublishSubmit$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, PublishModel publishModel2) {
                            boolean zBooleanValue = bool.booleanValue();
                            PublishModel model = publishModel2;
                            Intrinsics.checkNotNullParameter(model, "model");
                            C1D03 c1d03 = c1d03LIZ;
                            String publishId2 = publishId;
                            c1d03.getClass();
                            Intrinsics.checkNotNullParameter(publishId2, "publishId");
                            CollectionsKt__MutableCollectionsKt.removeAll((List) c1d03.LIZIZ, (Function1) new ALambdaS97S1000000_48(publishId2, 6));
                            if (zBooleanValue && (C1D01.LJFF() || StoryTabPublishManager.LIZLLL(model))) {
                                PublishSubject<C1D06> publishSubject = StoryTabPublishManager.LIZ;
                                StoryTabPublishManager.LIZLLL = TuplesKt.to(AccountProxyService.userService().getCurUserId(), Long.valueOf(SystemClock.elapsedRealtime()));
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    iAVPublishServicePublishService.addPublishCallback(storyTabPublishCallback, publishId);
                }
            }
        }
    }
}
