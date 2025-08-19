package com.bytedance.ies.ugc.aweme.book.book.share;

import X.C10EW;
import X.C10EY;
import X.C1349230l6c;
import X.C20662215mT;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV2;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class BookCommandParams extends ShareCommandParams {
    public static final BookCommandParams INSTANCE = new BookCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final HashMap<String, String> LJIIIZ(SharePackage sharePackage) {
        String strLJ;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1349230l6c c1349230l6c = ((BookSharePackage) sharePackage).a;
        HashMap<String, String> map = new HashMap<>();
        map.put("book_id", c1349230l6c.LIZ);
        C10EY c10ey = c1349230l6c.LIZIZ;
        String str = "";
        if (c10ey == null || (strLJ = c10ey.LJ()) == null) {
            strLJ = "";
        }
        map.put("book_name", strLJ);
        C10EY c10ey2 = c1349230l6c.LIZIZ;
        if (c10ey2 != null && (strLIZJ = c10ey2.LIZJ()) != null) {
            str = strLIZJ;
        }
        map.put("book_des", str);
        return map;
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        BookSharePackage bookSharePackage = (BookSharePackage) sharePackage;
        C1349230l6c c1349230l6c = bookSharePackage.a;
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.book.book.share.BookSharePackage");
        String str = bookSharePackage.a.LIZ;
        HashMap map = new HashMap();
        map.put("book_id", c1349230l6c.LIZ);
        return new CommandMessageV2(str, map, "douyin_book_share");
    }

    @Override // X.C1094460eTh
    public final void LIZLLL(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1349230l6c c1349230l6c = ((BookSharePackage) sharePackage).a;
        String string = sharePackage.getExtras().getString("click_button", "");
        BookDetailParams bookDetailParams = c1349230l6c.LIZJ;
        Intrinsics.checkNotNull(string);
        C10EW.LJIIIIZZ(i, bookDetailParams, string, "abandon");
    }

    @Override // X.C1094460eTh
    public final void LJII(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1349230l6c c1349230l6c = ((BookSharePackage) sharePackage).a;
        String string = sharePackage.getExtras().getString("click_button", "");
        BookDetailParams bookDetailParams = c1349230l6c.LIZJ;
        Intrinsics.checkNotNull(string);
        C10EW.LJIIIIZZ(i, bookDetailParams, string, "copy_code");
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final void LJIJ(int i, String enterFrom, SharePackage sharePackage) {
        String enterFrom2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1349230l6c c1349230l6c = ((BookSharePackage) sharePackage).a;
        String platform = sharePackage.getExtras().getString("click_button", "");
        BookDetailParams bookDetailParams = c1349230l6c.LIZJ;
        Intrinsics.checkNotNull(platform);
        Intrinsics.checkNotNullParameter(platform, "platform");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "book_detail");
        String bookId = null;
        if (bookDetailParams != null) {
            enterFrom2 = bookDetailParams.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_enter_from", enterFrom2);
        if (bookDetailParams != null) {
            bookId = bookDetailParams.getBookId();
        }
        eventMapBuilderNewBuilder.appendParam("book_id", bookId);
        eventMapBuilderNewBuilder.appendParam("platform", platform);
        eventMapBuilderNewBuilder.appendParam("schema_type", i);
        C10EW.LIZ(eventMapBuilderNewBuilder, bookDetailParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("token_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob", "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob", "shareTokenShow", "(ILcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;Ljava/lang/String;)V", "0");
    }
}
