package com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji;

import X.C08TJ;
import X.C08TK;
import X.C1734760v8R;
import X.C1735370v9Q;
import X.C1735400v9T;
import X.C1740710vI2;
import X.C1746130vQm;
import X.C1883590z0U;
import X.C2259671DPu;
import android.app.Application;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.EmojiSearchDialogAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class EmojiSearchDialogAdapter extends BaseAdapter<C1734760v8R> {
    public final int A;
    public final int B;
    public final int C;
    public C1735370v9Q D;
    public final int E;
    public final int F;
    public RecyclerView.ItemDecoration G;
    public final Lazy H;
    public C1735400v9T I;

    /* renamed from: J, reason: collision with root package name */
    public RecyclerView f10474J;
    public final C08TK x;
    public final EmojiChooseParams y;
    public final Application z;

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C08TJ c08tj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C08TJ) && (c08tj = (C08TJ) holder) != null) {
            c08tj.a.LIZ(c08tj.c, c08tj.getAdapterPosition());
        }
    }

    public final void LLLLZIL(RecyclerView rv) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(rv, "rv");
        if (this.y == null) {
            return;
        }
        this.f10474J = rv;
        ViewGroup.LayoutParams layoutParams = rv.getLayoutParams();
        if ((layoutParams instanceof RelativeLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMargins(this.E, 0, this.F, 0);
            RecyclerView.ItemDecoration itemDecoration = this.G;
            if (itemDecoration != null) {
                rv.removeItemDecoration(itemDecoration);
            }
            C2259671DPu c2259671DPuLJIJJLI = EmojiServiceProxy.get().LJIJJLI(EmojiColumnsHelper.LIZLLL(0, 0), ((Number) ((Pair) this.H.getValue()).getSecond()).intValue(), this.B, this.C);
            this.G = c2259671DPuLJIJJLI;
            if (c2259671DPuLJIJJLI != null) {
                rv.addItemDecoration(c2259671DPuLJIJJLI);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0f90, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C08TJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        C08TJ c08tj;
        final String str;
        View view;
        boolean z;
        if (this.y == null) {
            return;
        }
        if (viewHolder instanceof C08TJ) {
            c08tj = (C08TJ) viewHolder;
        } else {
            c08tj = null;
        }
        if (c08tj != null) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            C1734760v8R stickerBean = (C1734760v8R) obj;
            int iIntValue = ((Number) ((Pair) this.H.getValue()).getFirst()).intValue();
            Intrinsics.checkNotNullParameter(stickerBean, "stickerBean");
            c08tj.c = stickerBean;
            RemoteImageView remoteImageView = c08tj.b;
            if (remoteImageView != null) {
                GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                if (hierarchy != null) {
                    hierarchy.setPlaceholderImage(R.color.__res_0x7f060fa7);
                }
                UrlModel urlModelLJFF = stickerBean.LJFF();
                if (urlModelLJFF != null || (urlModelLJFF = stickerBean.LJIIJJI()) != null) {
                    LoadParams.Builder builder = new LoadParams.Builder(remoteImageView);
                    LoadParams loadParams = builder.LIZIZ;
                    loadParams.LJI = true;
                    loadParams.LIZIZ = urlModelLJFF;
                    C1746130vQm c1746130vQmUserFrescoImCache = IMInternalProxy.get().getImMainProxy().userFrescoImCache();
                    if (c1746130vQmUserFrescoImCache != null && c1746130vQmUserFrescoImCache.LIZ) {
                        z = true;
                    } else {
                        z = false;
                    }
                    builder.LIZIZ(z);
                    C1883590z0U.LIZIZ(builder.LIZ());
                }
                ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
                layoutParams.height = iIntValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
                remoteImageView.setContentDescription(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113e9a));
            }
        }
        C1735400v9T c1735400v9T = this.I;
        if (c1735400v9T != null && !c1735400v9T.LIZIZ && (str = c1735400v9T.LIZ) != null && viewHolder != null && (view = viewHolder.itemView) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0v9W
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView.LayoutManager layoutManager;
                    LinearLayoutManager linearLayoutManager;
                    C1735400v9T c1735400v9T2;
                    RecyclerView recyclerView = this.a.f10474J;
                    String str2 = null;
                    if (recyclerView != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    if ((layoutManager instanceof GridLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        int i2 = i;
                        String str3 = str;
                        EmojiSearchDialogAdapter emojiSearchDialogAdapter = this.a;
                        if (linearLayoutManager.findLastVisibleItemPosition() - 2 == i2) {
                            C1735400v9T c1735400v9T3 = emojiSearchDialogAdapter.I;
                            if (c1735400v9T3 != null) {
                                str2 = c1735400v9T3.LIZ;
                            }
                            if (Intrinsics.areEqual(str3, str2) && (c1735400v9T2 = emojiSearchDialogAdapter.I) != null && !c1735400v9T2.LIZIZ) {
                                c1735400v9T2.LIZIZ = true;
                                C1735370v9Q c1735370v9Q = emojiSearchDialogAdapter.D;
                                if (c1735370v9Q != null) {
                                    c1735370v9Q.LIZIZ(str3);
                                }
                            }
                        }
                    }
                }
            });
        }
    }

    public EmojiSearchDialogAdapter(C08TK emojiCallBack, EmojiChooseParams emojiChooseParams, String comeFrom) {
        boolean z;
        float fDip2Px;
        float fDip2Px2;
        Intrinsics.checkNotNullParameter(emojiCallBack, "emojiCallBack");
        Intrinsics.checkNotNullParameter(comeFrom, "comeFrom");
        this.x = emojiCallBack;
        this.y = emojiChooseParams;
        Application applicationLIZIZ = C1740710vI2.LIZIZ();
        this.z = applicationLIZIZ;
        this.A = applicationLIZIZ.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070661);
        this.B = (int) UIUtils.dip2Px(applicationLIZIZ, 12.0f);
        this.C = (int) UIUtils.dip2Px(applicationLIZIZ, 12.0f);
        if (emojiChooseParams != null && emojiChooseParams.isLandscape) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            fDip2Px = UIUtils.dip2Px(applicationLIZIZ, 32.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(applicationLIZIZ, 16.0f);
        }
        this.E = (int) fDip2Px;
        if (emojiChooseParams == null || emojiChooseParams.isLandscape) {
            fDip2Px2 = UIUtils.dip2Px(applicationLIZIZ, 16.0f);
        } else {
            fDip2Px2 = UIUtils.dip2Px(applicationLIZIZ, 16.0f);
        }
        this.F = (int) fDip2Px2;
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 338));
    }
}
