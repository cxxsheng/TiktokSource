package com.ss.android.ugc.aweme.dsp.luna;

import X.C1350340l8P;
import X.C2196331Aqq;
import X.C2197541Asn;
import X.C2197881AtL;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogTouchArea;
import com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog;
import com.ss.android.ugc.aweme.music.model.CollectDiversion;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.ui.DspLargeFontUtils;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS647S0200000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class GuideUseLunaNewStyle6Dialog extends BaseGuideUseLunaNewStyleDialog<CollectDiversion> {
    public static final C2197881AtL Companion = new Object() { // from class: X.1AtL
    };
    public final C1350340l8P adapter;
    public final DebounceOnClickListener clickListener;
    public TextView mainTitleView;
    public RecyclerView recyclerView;
    public TextView subTitleView;

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d23ef;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void onGuideUseDialogInfoLoadFail() {
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public DebounceOnClickListener getClickListener() {
        return this.clickListener;
    }

    private final void adaptForLargeFont() {
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.pl0);
        if (viewGroup != null) {
            Lazy lazy = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZ(viewGroup, getMComplianceView());
        }
        View ivClose = getIvClose();
        if (ivClose != null) {
            Lazy lazy2 = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(ivClose, null);
        }
        ImageView ivDirectlyGuide = getIvDirectlyGuide();
        if (ivDirectlyGuide != null) {
            Lazy lazy3 = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(ivDirectlyGuide, null);
        }
    }

    public final List<String> getCollectSongIdList() {
        Integer diversionSongStrategy = getDiversionSongStrategy();
        ArrayList arrayList = null;
        if (diversionSongStrategy != null) {
            if ((diversionSongStrategy.intValue() & 1) != 1) {
                return null;
            }
            Collection collection = this.adapter.mItems;
            Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
            arrayList = new ArrayList();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                String lunaSongId = ((MusicDiversion) it.next()).getLunaSongId();
                if (lunaSongId != null) {
                    arrayList.add(lunaSongId);
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void initView() {
        super.initView();
        TextView textView = (TextView) findViewById(R.id.yb6);
        this.subTitleView = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, getClickListener());
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.wp__res_0x7f0a94ac);
        this.recyclerView = recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.adapter);
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        TextView musicNameView = getMusicNameView();
        if (musicNameView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(musicNameView, getClickListener());
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        adaptForLargeFont();
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public DialogTouchArea onTouchAreaClick(View view) {
        DialogTouchArea dialogTouchAreaOnTouchAreaClick = super.onTouchAreaClick(view);
        if (dialogTouchAreaOnTouchAreaClick == null) {
            if (Intrinsics.areEqual(view, this.subTitleView)) {
                return DialogTouchArea.SubTitle;
            }
            return null;
        }
        return dialogTouchAreaOnTouchAreaClick;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void initData(C2197541Asn config) {
        CollectDiversion collectDiversion;
        Intrinsics.checkNotNullParameter(config, "config");
        TextView musicNameView = getMusicNameView();
        if (musicNameView != null) {
            musicNameView.setText(config.LIZIZ);
        }
        TextView textView = this.subTitleView;
        if (textView != null) {
            textView.setText(config.LIZJ);
        }
        C2196331Aqq c2196331Aqq = config.LJIILJJIL;
        if (c2196331Aqq != null) {
            collectDiversion = c2196331Aqq.LJFF;
        } else {
            collectDiversion = null;
        }
        onGuideUseDialogInfoLoadSuccess(collectDiversion);
        setDiversionSongStrategy(16);
        super.initData(config);
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void onGuideUseDialogInfoLoadSuccess(CollectDiversion collectDiversion) {
        TextView textView;
        boolean z;
        if (collectDiversion != null) {
            List<MusicDiversion> musicDiversionList = collectDiversion.getMusicDiversionList();
            if (musicDiversionList != null) {
                C1350340l8P c1350340l8P = this.adapter;
                if (musicDiversionList.size() > 10) {
                    z = true;
                } else {
                    z = false;
                }
                c1350340l8P.setShowFooter(z);
                this.adapter.setData(musicDiversionList.subList(0, RangesKt___RangesKt.coerceAtMost(musicDiversionList.size(), 10)));
            }
            if (collectDiversion.getDiversionCount() > 0 && (textView = this.subTitleView) != null) {
                textView.setText(GuideUseLunaUtils.LJIJJ(getConfig().LIZJ, collectDiversion.getDiversionCountStr(), getContext().getResources().getString(R.string.__res_0x7f113846)));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideUseLunaNewStyle6Dialog(Context context, final C2197541Asn config) throws Resources.NotFoundException {
        super(context, config);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        String string = context.getResources().getString(R.string.__res_0x7f113845);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C1350340l8P c1350340l8P = new C1350340l8P(string, new ALambdaS647S0200000_46(this, config, 1), new ALambdaS518S0200000_46(this, config, 50));
        c1350340l8P.setShowFooter(true);
        this.adapter = c1350340l8P;
        this.clickListener = new DebounceOnClickListener() { // from class: X.1At1
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                if (view != null) {
                    if (Intrinsics.areEqual(view, this.a.getIvClose())) {
                        this.a.onCloseButtonClick(view);
                    } else if (Intrinsics.areEqual(view, this.a.getMDownloadButton())) {
                        this.a.onDownloadButtonClick(view);
                    }
                }
                DialogTouchArea dialogTouchAreaOnTouchAreaClick = this.a.onTouchAreaClick(view);
                if (dialogTouchAreaOnTouchAreaClick != null) {
                    BaseGuideUseLunaNewStyleDialog.updateTouchAreaThenLog$default(this.a, config.LJIJJ, dialogTouchAreaOnTouchAreaClick, null, 2, null);
                }
            }
        };
    }
}
