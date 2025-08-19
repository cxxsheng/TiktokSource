package com.bytedance.minigame.merge.appbase.media.chooser.adapter;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.media.BdpFolder;
import com.bytedance.minigame.merge.appbase.media.BdpMediaEntity;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.ss.android.ugc.aweme.R;
import java.text.MessageFormat;
import java.util.ArrayList;

/* loaded from: classes30.dex */
public class BdpFolderAdapter extends BaseAdapter {
    public ArrayList<BdpFolder> folders;
    public int lastSelected;
    public Context mContext;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.folders.size();
    }

    public ArrayList<BdpMediaEntity> getSelectMedias() {
        return this.folders.get(this.lastSelected).getMedias();
    }

    public void updateAdapter(ArrayList<BdpFolder> arrayList) {
        this.folders = arrayList;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public BdpFolder getItem(int i) {
        return this.folders.get(i);
    }

    public void setSelectIndex(int i) {
        if (this.lastSelected == i) {
            return;
        }
        this.lastSelected = i;
        notifyDataSetChanged();
    }

    public BdpFolderAdapter(ArrayList<BdpFolder> arrayList, Context context) {
        this.folders = arrayList;
        this.mContext = context;
    }

    public class FolderViewHolder {
        public ImageView cover;
        public ImageView indicator;
        public TextView name;
        public TextView path;
        public TextView size;

        public FolderViewHolder(View view) {
            this.cover = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aw__res_0x7f0a0a37);
            this.name = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.axt);
            this.path = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.axw);
            this.size = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ax1);
            this.indicator = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aw__res_0x7f0a0a3a);
            view.setTag(this);
        }
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
        FolderViewHolder folderViewHolder;
        int i2 = 0;
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.mContext), R.layout.__res_0x7f0d058b, viewGroup, false);
            folderViewHolder = new FolderViewHolder(view);
        } else {
            folderViewHolder = (FolderViewHolder) view.getTag();
        }
        BdpFolder item = getItem(i);
        if (item.getMedias().size() > 0) {
            BdpMediaEntity bdpMediaEntity = item.getMedias().get(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(bdpMediaEntity.path);
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(StringBuilderCache.release(sb)));
            bdpLoadImageOptions.targetView = folderViewHolder.cover;
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.mContext, bdpLoadImageOptions);
        } else {
            folderViewHolder.cover.setImageDrawable(ResUtils.getDrawable(this.mContext, R.drawable.__res_0x7f0809d2));
        }
        folderViewHolder.name.setText(item.name);
        folderViewHolder.size.setText(MessageFormat.format("{0}{1}", Integer.valueOf(item.getMedias().size()), UIUtils.getString(this.mContext, R.string.__res_0x7f115c8b)));
        ImageView imageView = folderViewHolder.indicator;
        if (this.lastSelected != i) {
            i2 = 4;
        }
        imageView.setVisibility(i2);
        return view;
    }
}
