package com.bytedance.minigame.merge.app.minigame.live.module.living.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.living.data.MessageEntity;
import com.bytedance.minigame.merge.app.minigame.live.module.util.GLiveUIUtil;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GLiveMessageAdapter extends RecyclerView.Adapter<MessageItemHolder> {
    public final View.OnLongClickListener listener;
    public List<MessageEntity> mData;
    public long mDataSum;
    public final GameLiveServiceImpl service;

    public static final class MessageItemHolder extends RecyclerView.ViewHolder {
        public final TextView tvContent;

        public final TextView getTvContent() {
            return this.tvContent;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MessageItemHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.tvContent = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qz7);
        }
    }

    public final long getDataSum() {
        return this.mDataSum;
    }

    public final View.OnLongClickListener getListener() {
        return this.listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mData.size();
    }

    public final void setDataList(List<MessageEntity> list, long j) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.mDataSum = j;
        this.mData = list;
        notifyDataSetChanged();
    }

    public GLiveMessageAdapter(GameLiveServiceImpl service, View.OnLongClickListener listener) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.service = service;
        this.listener = listener;
        this.mData = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(MessageItemHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getTvContent().setText(GLiveUIUtil.INSTANCE.fromHtml(this.service, holder.getTvContent(), this.mData.get(i).getContent()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public MessageItemHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d256e, parent, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, this.listener);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return new MessageItemHolder(view);
    }
}
