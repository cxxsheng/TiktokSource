package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class Image implements Slab {
    public Filter filter;
    public FilterBean filterBean;
    public ImageBizData imageBizData;
    public Pair<Integer, Integer> size;
    public List<? extends StickerItemModel> stickerItemModelList;
    public String path = "";
    public String originPath = "";
    public String url = "";
    public ArrayList<Sticker> stickers = new ArrayList<>();

    public final Filter getFilter() {
        return this.filter;
    }

    public final FilterBean getFilterBean() {
        return this.filterBean;
    }

    public final ImageBizData getImageBizData() {
        return this.imageBizData;
    }

    public final String getOriginPath() {
        return this.originPath;
    }

    public final String getPath() {
        return this.path;
    }

    public final Pair<Integer, Integer> getSize() {
        return this.size;
    }

    public final List<StickerItemModel> getStickerItemModelList() {
        return this.stickerItemModelList;
    }

    public final ArrayList<Sticker> getStickers() {
        return this.stickers;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setFilterBean(FilterBean filterBean) {
        this.filterBean = filterBean;
    }

    public final void setSize(Pair<Integer, Integer> pair) {
        this.size = pair;
    }

    public final void setStickerItemModelList(List<? extends StickerItemModel> list) {
        this.stickerItemModelList = list;
    }

    public final void setOriginPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.originPath = str;
    }

    public final void setPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public final ImageBizData bizData(Function1<? super ImageBizData, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ImageBizData imageBizData = new ImageBizData();
        initSlab(imageBizData, init);
        return imageBizData;
    }

    public final CustomSticker customSticker(Function1<? super CustomSticker, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        CustomSticker customSticker = new CustomSticker();
        initSticker(customSticker, init);
        return customSticker;
    }

    public final Filter filter(Function1<? super Filter, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Filter filter = new Filter();
        initSlab(filter, init);
        return filter;
    }

    public final FlashSticker flashSticker(Function1<? super FlashSticker, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FlashSticker flashSticker = new FlashSticker();
        initSticker(flashSticker, init);
        return flashSticker;
    }

    public final InfoSticker infoSticker(Function1<? super InfoSticker, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        InfoSticker infoSticker = new InfoSticker();
        initSticker(infoSticker, init);
        return infoSticker;
    }

    public final TextSticker textSticker(Function1<? super TextSticker, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        TextSticker textSticker = new TextSticker();
        initSticker(textSticker, init);
        return textSticker;
    }

    private final <T extends Sticker> T initSticker(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.stickers.add(t2);
        return t2;
    }

    private final <T extends Slab> T initSlab(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        if (t2 instanceof Filter) {
            this.filter = (Filter) t2;
        } else if (t2 instanceof ImageBizData) {
            this.imageBizData = (ImageBizData) t2;
            return t2;
        }
        return t2;
    }
}
