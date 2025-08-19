package com.ss.android.ugc.aweme.im.sdk.relations.split;

import X.C1707880uR5;
import X.C1749930vWu;
import X.C1853330yDg;
import X.C1853340yDh;
import X.C1853370yDk;
import X.C1853380yDl;
import X.C1853390yDm;
import X.C1853400yDn;
import X.C504220JjF;
import Y.ACallableS129S0200000_36;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS41S0300100_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FamiliarTopAdapter extends BaseAdapter<Object> {
    public final Context x;
    public final C504220JjF<Object> y;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return 1;
    }

    public FamiliarTopAdapter(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.x = context;
        this.y = new C504220JjF<>(FamiliarTopAdapterKt.LIZ);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C1853340yDh c1853340yDh;
        C1853330yDg c1853330yDg;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C1853340yDh) && (c1853330yDg = (c1853340yDh = (C1853340yDh) holder).h) != null) {
            ImTask.callInBackground("FamiliarTopViewHolder_onAttach", new ACallableS129S0200000_36(c1853330yDg, c1853340yDh, 10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<Object> list) {
        C1853330yDg c1853330yDg;
        Intrinsics.checkNotNullParameter(list, "list");
        List listEmptyList = this.mItems;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.size() != list.size()) {
            IMLog.i("msg_split force refreshData for size not equal");
            this.mItems = list;
            notifyDataSetChanged();
            return;
        }
        int size = listEmptyList.size();
        for (int i = 0; i < size; i++) {
            Object obj = listEmptyList.get(i);
            C1853330yDg c1853330yDg2 = null;
            if (obj instanceof C1853330yDg) {
                c1853330yDg = (C1853330yDg) obj;
            } else {
                c1853330yDg = null;
            }
            Object obj2 = list.get(i);
            if (obj2 instanceof C1853330yDg) {
                c1853330yDg2 = (C1853330yDg) obj2;
            }
            if (c1853330yDg == null || c1853330yDg2 == null || !Intrinsics.areEqual(c1853330yDg.LIZ, c1853330yDg2.LIZ)) {
                IMLog.i("msg_split force refreshData for id not equal");
                this.mItems = list;
                notifyDataSetChanged();
                return;
            }
        }
        if ((!listEmptyList.isEmpty()) && (!list.isEmpty())) {
            IMLog.i("msg_split setData calculateSessionListDiff");
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.y.LIZIZ.incrementAndGet();
            this.y.LIZ(listEmptyList, list, null, new ALambdaS41S0300100_12(jCurrentTimeMillis, (long) listEmptyList, (List<? extends Object>) list, (List<? extends Object>) this, (FamiliarTopAdapter) 0), new ALambdaS485S0200000_12(this, (FamiliarTopAdapter) list, (List<? extends Object>) 141));
            return;
        }
        IMLog.i("msg_split force refreshData for empty list");
        this.mItems = list;
        notifyDataSetChanged();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg_split onCreateBasicViewHolder, viewType = ");
        sb.append(i);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.x), R.layout.__res_0x7f0d18fc, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C1853340yDh(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bad type in onCreateBasicViewHolder ");
        sb2.append(i);
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1853340yDh c1853340yDh;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg_split onBindBasicViewHolder, position = ");
        sb.append(i);
        IMLog.i(StringBuilderCache.release(sb));
        if ((viewHolder instanceof C1853340yDh) && (c1853340yDh = (C1853340yDh) viewHolder) != null) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.split.FriendTabTopData");
            C1853330yDg sessionData = (C1853330yDg) obj;
            Intrinsics.checkNotNullParameter(sessionData, "sessionData");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("msg_split bind position = ");
            sb2.append(i);
            sb2.append(", title is ");
            sb2.append(sessionData.LJ);
            sb2.append(", avatar = ");
            sb2.append(sessionData.LJFF);
            sb2.append(" sortOrder = ");
            sb2.append(sessionData.LJIIIIZZ);
            sb2.append(", unreadCount is ");
            sb2.append(sessionData.LJI);
            sb2.append(", onLineState = ");
            sb2.append(sessionData.LJII);
            sb2.append(", id = ");
            sb2.append(sessionData.LIZ);
            IMLog.i(StringBuilderCache.release(sb2));
            c1853340yDh.h = sessionData;
            c1853340yDh.g = sessionData.LJIIJ;
            c1853340yDh.h2(sessionData);
            AvatarImageView avatarImageView = c1853340yDh.b;
            int i2 = sessionData.LIZLLL;
            if (avatarImageView != null) {
                if (i2 != 0) {
                    if (i2 == 20) {
                        C1749930vWu.LIZ(avatarImageView, true);
                    }
                } else {
                    C1749930vWu.LIZ(avatarImageView, false);
                }
            }
            if (sessionData.LJII && sessionData.LJI <= 0) {
                ImageView imageView = c1853340yDh.c;
                if (imageView != null) {
                    C1707880uR5.LJFF(imageView);
                }
            } else {
                ImageView imageView2 = c1853340yDh.c;
                if (imageView2 != null) {
                    C1707880uR5.LIZLLL(imageView2);
                }
            }
            c1853340yDh.i2(sessionData.LJI);
            AppCompatTextView appCompatTextView = c1853340yDh.f;
            if (appCompatTextView != null) {
                appCompatTextView.setText(sessionData.LJ);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        List list;
        boolean z;
        C1853340yDh c1853340yDh;
        C1853340yDh c1853340yDh2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg_split onBindBasicViewHolder, position = ");
        sb.append(i);
        IMLog.i(StringBuilderCache.release(sb));
        if ((!payloads.isEmpty()) && payloads.size() == 1) {
            Object obj = payloads.get(0);
            Integer numValueOf = null;
            if (obj instanceof List) {
                list = (List) obj;
            } else {
                list = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("msg_split onBindBasicViewHolder, position = ");
            sb2.append(i);
            sb2.append(", realPayloads = ");
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            }
            sb2.append(numValueOf);
            IMLog.i(StringBuilderCache.release(sb2));
            Object obj2 = this.mItems.get(i);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.split.FriendTabTopData");
            C1853330yDg currentData = (C1853330yDg) obj2;
            if (list != null && (!list.isEmpty())) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if ((holder instanceof C1853340yDh) && (c1853340yDh2 = (C1853340yDh) holder) != null) {
                    Intrinsics.checkNotNullParameter(currentData, "currentData");
                    c1853340yDh2.h = currentData;
                    if (list != null) {
                        for (Object obj3 : list) {
                            if (obj3 instanceof C1853380yDl) {
                                IMLog.i("msg_split bindForActiveStatus");
                                if (currentData.LJII && currentData.LJI <= 0) {
                                    ImageView imageView = c1853340yDh2.c;
                                    if (imageView != null) {
                                        C1707880uR5.LJFF(imageView);
                                    }
                                } else {
                                    ImageView imageView2 = c1853340yDh2.c;
                                    if (imageView2 != null) {
                                        C1707880uR5.LIZLLL(imageView2);
                                    }
                                }
                            } else if (obj3 instanceof C1853370yDk) {
                                IMLog.i("msg_split bindAvatar");
                                c1853340yDh2.h2(currentData);
                                AvatarImageView avatarImageView = c1853340yDh2.b;
                                int i2 = currentData.LIZLLL;
                                if (avatarImageView != null) {
                                    if (i2 != 0) {
                                        if (i2 == 20) {
                                            C1749930vWu.LIZ(avatarImageView, true);
                                        }
                                    } else {
                                        C1749930vWu.LIZ(avatarImageView, false);
                                    }
                                }
                            } else if (obj3 instanceof C1853390yDm) {
                                IMLog.i("msg_split bindForTitle");
                                AppCompatTextView appCompatTextView = c1853340yDh2.f;
                                if (appCompatTextView != null) {
                                    appCompatTextView.setText(currentData.LJ);
                                }
                            } else if (obj3 instanceof C1853400yDn) {
                                IMLog.i("msg_split bindForUnread");
                                c1853340yDh2.i2(currentData.LJI);
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if ((holder instanceof C1853340yDh) && (c1853340yDh = (C1853340yDh) holder) != null) {
                Intrinsics.checkNotNullParameter(currentData, "currentData");
                c1853340yDh.h = currentData;
                c1853340yDh.g = currentData.LJIIJ;
                return;
            }
            return;
        }
        super.onBindViewHolder(holder, i, payloads);
    }
}
