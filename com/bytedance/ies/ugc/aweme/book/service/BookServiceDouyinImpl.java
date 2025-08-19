package com.bytedance.ies.ugc.aweme.book.service;

import X.C10E4;
import X.C10E8;
import X.C10EA;
import X.C10EF;
import X.C10EG;
import X.C19254410Eh;
import X.C19257010Fh;
import X.C19257110Fi;
import X.C19314210aX;
import Y.AObjectS503S0100000_24;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.book.anchor.BookAnchorInfo;
import com.bytedance.ies.ugc.aweme.book.book.base.LearningScene;
import com.bytedance.ies.ugc.aweme.book.book.comment.CommentDialogFragment;
import com.bytedance.ies.ugc.aweme.book.book.detail.BookMobExtension;
import com.bytedance.ies.ugc.aweme.book.book.detail.LearningBookDetailDataExtension;
import com.bytedance.ies.ugc.aweme.book.book.detail.LearningComponentExtension;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.utils.VideoBookDetailFeedParam;
import com.bytedance.ies.ugc.aweme.book.book.utils.VideoBookDetailUIExtension;
import com.bytedance.ies.ugc.aweme.book_api.IBookService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes33.dex */
public final class BookServiceDouyinImpl implements IBookService {
    public static volatile BookServiceDouyinImpl LIZ;

    public static BookServiceDouyinImpl LIZ() {
        if (LIZ == null) {
            synchronized (BookServiceDouyinImpl.class) {
                if (LIZ == null) {
                    LIZ = new BookServiceDouyinImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final void createBoolPublishExtension(ArrayList<Pair<Class<?>, IAVPublishExtension<?>>> extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
    }

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final void openBookCommentInput(Context context, C10EG commentParams, Function0<Unit> successCallback) {
        Intrinsics.checkNotNullParameter(commentParams, "commentParams");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        C19254410Eh c19254410Eh = CommentDialogFragment.Companion;
        String str = commentParams.LIZ;
        if (str == null) {
            str = "";
        }
        C10EA c10ea = new C10EA(new BookDetailParams(str, commentParams.LJII, commentParams.LJIIIIZZ, null, null, false, false, null, Boolean.FALSE, null, null, null, false, 0L), null, new C10EF(commentParams.LIZ, commentParams.LIZIZ, commentParams.LJFF, commentParams.LIZJ, commentParams.LIZLLL, commentParams.LJ, commentParams.LJI, 128), C10E8.LIZIZ, new C10E4(3, (AObjectS503S0100000_24) successCallback, null, null), null, 34);
        c19254410Eh.getClass();
        C19254410Eh.LIZ(context, c10ea, null);
    }

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final Object createBookAnchor(Object obj, ViewGroup parent, String eventType, Activity activity) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (obj instanceof BookAnchorInfo) {
            return obj;
        }
        return new BookAnchorInfo(parent, activity, eventType);
    }

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final boolean openBookDetail(Context context, String str, String str2, boolean z) {
        if (context == null || str == null) {
            return false;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://book/detail");
        smartRouteBuildRoute.withParam("book_id", str);
        smartRouteBuildRoute.withParam("enter_from", "scan_qr_code");
        smartRouteBuildRoute.withParam("enter_method", "scan_qr_code");
        smartRouteBuildRoute.withParam("full_screen", true);
        smartRouteBuildRoute.open();
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final void openBookDetailVideo(Context context, Aweme aweme, String schema, String str) {
        BookDetailParams bookDetailParams;
        String fromGroupId;
        String str2 = str;
        String str3 = "";
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (context == null) {
            return;
        }
        try {
            Uri uri = Uri.parse(schema);
            String queryParameter = uri.getQueryParameter("from_book_id");
            if (queryParameter == null) {
                queryParameter = "";
            }
            String queryParameter2 = uri.getQueryParameter("enter_from");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            String queryParameter3 = uri.getQueryParameter("enter_method");
            if (queryParameter3 == null) {
                queryParameter3 = "";
            }
            String queryParameter4 = uri.getQueryParameter("previous_enter_from");
            if (queryParameter4 != null) {
                str2 = queryParameter4;
            }
            String queryParameter5 = uri.getQueryParameter("group_id");
            if (queryParameter5 == null) {
                if (aweme == null) {
                    queryParameter5 = null;
                } else {
                    queryParameter5 = aweme.getAid();
                }
            }
            String queryParameter6 = uri.getQueryParameter("author_id");
            if (queryParameter6 == null) {
                if (aweme == null) {
                    queryParameter6 = null;
                } else {
                    queryParameter6 = aweme.getAuthorUid();
                }
            }
            String queryParameter7 = uri.getQueryParameter("show_book_detail");
            if (queryParameter7 == null) {
                queryParameter7 = "0";
            }
            bookDetailParams = new BookDetailParams(queryParameter, queryParameter2, queryParameter3, queryParameter5, queryParameter6, false, false, str2, Boolean.valueOf(Intrinsics.areEqual(queryParameter7, ProfileManager.VERSION)), null, null, uri.getQueryParameter("log_extra"), false, 0L);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.boo.boo.ut.SchemaUtils", "getBookDetailVideoParams", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            bookDetailParams = new BookDetailParams("", null, null, null, null, false, false, null, Boolean.FALSE, null, null, null, false, 0L);
        }
        C19257110Fi c19257110Fi = new C19257110Fi(LearningScene.ID.BOOK_BOTTOM_BAR);
        String enterFrom = bookDetailParams.getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        c19257110Fi.LIZIZ = enterFrom;
        String enterMethod = bookDetailParams.getEnterMethod();
        if (enterMethod == null) {
            enterMethod = "";
        }
        c19257110Fi.LIZJ = enterMethod;
        c19257110Fi.LIZ("book_id", bookDetailParams.getBookId());
        String previousEnterFrom = bookDetailParams.getPreviousEnterFrom();
        if (previousEnterFrom == null) {
            previousEnterFrom = "";
        }
        c19257110Fi.LIZ("previous_enter_from", previousEnterFrom);
        Map<String, String> logExtraMap = bookDetailParams.getLogExtraMap();
        if (logExtraMap != null) {
            for (Map.Entry<String, String> entry : logExtraMap.entrySet()) {
                c19257110Fi.LIZ(entry.getKey(), entry.getValue());
            }
        }
        String str4 = c19257110Fi.LIZIZ;
        String str5 = c19257110Fi.LIZJ;
        int i = c19257110Fi.LIZLLL;
        HashMap<String, String> map = c19257110Fi.LIZ;
        new LearningScene(str4, str5, i, map);
        VideoBookDetailFeedParam videoBookDetailFeedParam = new VideoBookDetailFeedParam();
        videoBookDetailFeedParam.setEnterFrom(str4);
        videoBookDetailFeedParam.setEnterMethodValue(str5);
        videoBookDetailFeedParam.setPageType(i);
        if (aweme == null || (fromGroupId = aweme.getAid()) == null) {
            fromGroupId = bookDetailParams.getFromGroupId();
        }
        videoBookDetailFeedParam.setAid(fromGroupId);
        videoBookDetailFeedParam.setExtra(map);
        videoBookDetailFeedParam.setBookDetailFeedParam(bookDetailParams);
        C19257010Fh c19257010Fh = LearningBookDetailDataExtension.Companion;
        String bookId = bookDetailParams.getBookId();
        c19257010Fh.getClass();
        Intrinsics.checkNotNullParameter(bookId, "<set-?>");
        LearningBookDetailDataExtension.fromBookId = bookId;
        String fromGroupId2 = bookDetailParams.getFromGroupId();
        if (fromGroupId2 != null) {
            str3 = fromGroupId2;
        }
        LearningBookDetailDataExtension.fromItemId = str3;
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        detailFeedRouterBuildRoute.dataExtension(LearningBookDetailDataExtension.class, null);
        detailFeedRouterBuildRoute.mobExtension(BookMobExtension.class);
        detailFeedRouterBuildRoute.componentExtension(LearningComponentExtension.class);
        detailFeedRouterBuildRoute.uiExtension(VideoBookDetailUIExtension.class);
        detailFeedRouterBuildRoute.feedParam(videoBookDetailFeedParam);
        detailFeedRouterBuildRoute.withParam("override_transition", true);
        detailFeedRouterBuildRoute.withParam("override_enter_transition", R.anim.slide_in_right);
        detailFeedRouterBuildRoute.withParam("override_exit_transition", 0);
        detailFeedRouterBuildRoute.withParam("override_close_enter_transition", 0);
        detailFeedRouterBuildRoute.withParam("override_close_exit_transition", R.anim.slide_out_right);
        detailFeedRouterBuildRoute.withParam("override_silent_transition", R.anim.__res_0x7f0101c8);
        detailFeedRouterBuildRoute.withParam(" outside_click_time_stamp", System.currentTimeMillis());
        detailFeedRouterBuildRoute.open();
    }

    @Override // com.bytedance.ies.ugc.aweme.book_api.IBookService
    public final boolean openBookDetail(Context context, String schema, Aweme aweme, String str, boolean z, Function1<? super Boolean, Unit> function1) {
        boolean z2;
        BookDetailParams bookDetailParams;
        boolean z3;
        String str2 = str;
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context);
        if (fragmentActivityTryAsFragmentActivity == null) {
            return false;
        }
        if (schema != null && StringsKt__StringsJVMKt.startsWith(schema, "aweme://book/detail", false)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, schema);
            smartRouteBuildRoute.withParam("enter_from", str2);
            smartRouteBuildRoute.open();
            return false;
        }
        if (fragmentActivityTryAsFragmentActivity.getSupportFragmentManager().isDestroyed()) {
            return false;
        }
        if (z) {
            SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(context, schema);
            smartRouteBuildRoute2.withParam("enter_from", str2);
            smartRouteBuildRoute2.open();
            return true;
        }
        Intrinsics.checkNotNull(schema);
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            Uri uri = Uri.parse(schema);
            String queryParameter = uri.getQueryParameter("book_id");
            String str3 = "";
            if (queryParameter == null) {
                queryParameter = "";
            }
            String queryParameter2 = uri.getQueryParameter("enter_method");
            String queryParameter3 = uri.getQueryParameter("previous_enter_from");
            String queryParameter4 = uri.getQueryParameter("enter_from");
            if (queryParameter4 != null) {
                str2 = queryParameter4;
            }
            String queryParameter5 = uri.getQueryParameter("from_group_id");
            if (queryParameter5 == null) {
                if (aweme == null) {
                    queryParameter5 = null;
                } else {
                    queryParameter5 = aweme.getAid();
                }
            }
            String queryParameter6 = uri.getQueryParameter("from_author_id");
            if (queryParameter6 == null) {
                if (aweme == null) {
                    queryParameter6 = null;
                } else {
                    queryParameter6 = aweme.getAuthorUid();
                }
            }
            boolean booleanQueryParameter = uri.getBooleanQueryParameter("full_screen", z);
            String queryParameter7 = uri.getQueryParameter("full_screen");
            if (queryParameter7 == null) {
                queryParameter7 = "0";
            }
            String queryParameter8 = uri.getQueryParameter("show_type");
            if (queryParameter8 != null) {
                str3 = queryParameter8;
            }
            String queryParameter9 = uri.getQueryParameter("default_tab");
            String queryParameter10 = uri.getQueryParameter("cid");
            String queryParameter11 = uri.getQueryParameter("log_extra");
            if (!booleanQueryParameter && !Intrinsics.areEqual(queryParameter7, ProfileManager.VERSION)) {
                z3 = false;
            } else {
                z3 = true;
            }
            bookDetailParams = new BookDetailParams(queryParameter, str2, queryParameter2, queryParameter5, queryParameter6, z3, false, queryParameter3, Boolean.valueOf(Intrinsics.areEqual(str3, ProfileManager.VERSION)), queryParameter9, queryParameter10, queryParameter11, false, 0L);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.boo.boo.ut.SchemaUtils", "getBookDetailParams", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            bookDetailParams = new BookDetailParams("", null, null, null, null, false, false, null, Boolean.FALSE, null, null, null, false, 0L);
        }
        C19314210aX.LIZ(fragmentActivityTryAsFragmentActivity, bookDetailParams, null, function1, 4).show(fragmentActivityTryAsFragmentActivity.getSupportFragmentManager(), "book_detail_fragment");
        return true;
    }
}
