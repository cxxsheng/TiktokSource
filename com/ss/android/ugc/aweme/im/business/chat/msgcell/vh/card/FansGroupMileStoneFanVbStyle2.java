package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card;

import X.C1730810v24;
import android.view.View;
import android.view.ViewStub;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.FansGroupMileStoneFanVbStyle2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.model.GreetEmojiList;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.exview.ExViewStub;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS349S0300000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FansGroupMileStoneFanVbStyle2 extends ExViewStub {
    public C1730810v24 a;
    public RecyclerView b;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1aa4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FansGroupMileStoneFanVbStyle2(ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.b = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.vfp);
        C1730810v24 c1730810v24 = new C1730810v24();
        this.a = c1730810v24;
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setAdapter(c1730810v24);
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 0, false));
        }
    }

    public final void LIZJ(final FansGroupMileStoneContent content, Message msg) throws Throwable {
        String str;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1730810v24 c1730810v24 = this.a;
        if (c1730810v24 != null) {
            c1730810v24.y = new ALambdaS349S0300000_34(content, this, msg, 3);
        }
        if (content.getWishStickerList() != null) {
            List<Emoji> wishStickerList = content.getWishStickerList();
            C1730810v24 c1730810v242 = this.a;
            if (c1730810v242 != null) {
                c1730810v242.submitList(wishStickerList, null);
                return;
            }
            return;
        }
        int mileStoneType = content.getMileStoneType();
        if (mileStoneType != 1) {
            if (mileStoneType != 2) {
                str = "";
            } else {
                str = "6";
            }
        } else {
            str = "4";
        }
        Single.fromObservable(ChatRoomApiUtil.LIZ.fetchMileStoneEmoji(str)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<GreetEmojiList>() { // from class: X.0uZ9
            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(GreetEmojiList greetEmojiList) {
                Boolean boolValueOf;
                GreetEmojiList response = greetEmojiList;
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.getEmojiList() != null) {
                    boolValueOf = Boolean.valueOf(!r0.isEmpty());
                } else {
                    boolValueOf = null;
                }
                if (boolValueOf == Boolean.TRUE) {
                    content.setWishStickerList(response.getEmojiList());
                    FansGroupMileStoneFanVbStyle2 fansGroupMileStoneFanVbStyle2 = this;
                    List<Emoji> wishStickerList2 = content.getWishStickerList();
                    C1730810v24 c1730810v243 = fansGroupMileStoneFanVbStyle2.a;
                    if (c1730810v243 != null) {
                        c1730810v243.submitList(wishStickerList2, null);
                    }
                }
            }
        });
    }
}
