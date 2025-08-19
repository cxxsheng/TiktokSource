package kotlin.jvm.internal;

import X.AbstractC1069060doj;
import X.AbstractC1082920eB5;
import X.C0CVW;
import X.C0HAM;
import X.C0KIM;
import X.C1076250e0K;
import X.C1084170eD6;
import X.C1197360h9f;
import X.C1200340hET;
import X.C1201570hGS;
import X.C1202310hHe;
import X.C1202330hHg;
import X.C776220UQf;
import X.InterfaceC1201340hG5;
import X.InterfaceC1214670hba;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.popover.menu.DuxPopoverMenuView;
import com.bytedance.dux.popover.menu.PopoverMenuLinearLayout;
import com.bytedance.dux.toast.DuxToastV2;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.commodity.view.ExtendAlbumViewV2;
import com.ss.android.ugc.aweme.discover.commodity.view.adapter.ExtendAlbumV2Adapter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.module.DPPC2FeedViewPagerPresenter;
import com.ss.android.ugc.aweme.search.ai.basecore.component.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextMarkdownControlPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiShareQrChannelPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiWebShareQrCodeParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.AiRequestState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.network.SearchAiNetDelegateModule;
import com.ss.android.ugc.aweme.search.component.ui.event.Type;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum.HorizonSearchTagPresenter;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagView;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes20.dex */
public class ALambdaS602S0200000_26 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS602S0200000_26(DuxPopoverMenuView duxPopoverMenuView, PopoverMenuLinearLayout popoverMenuLinearLayout, int i) {
        super(2);
        this.$t = i;
        this.l1 = duxPopoverMenuView;
        this.l0 = popoverMenuLinearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS602S0200000_26(ExtendAlbumViewV2 extendAlbumViewV2, ExtendAlbumViewV2 extendAlbumViewV22, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l1 = extendAlbumViewV2;
        this.l0 = extendAlbumViewV22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS602S0200000_26(DPPC2FeedViewPagerPresenter dPPC2FeedViewPagerPresenter, DetailPagePanelParams detailPagePanelParams, int i) {
        super(2);
        this.$t = i;
        this.l1 = dPPC2FeedViewPagerPresenter;
        this.l0 = detailPagePanelParams;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS602S0200000_26(FragmentActivity fragmentActivity, InterfaceC1201340hG5 interfaceC1201340hG5, int i) {
        super(2);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = interfaceC1201340hG5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS602S0200000_26(FragmentActivity fragmentActivity, InterfaceC1214670hba interfaceC1214670hba, int i) {
        super(2);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = interfaceC1214670hba;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS602S0200000_26 aLambdaS602S0200000_26, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        ((Number) obj2).intValue();
        ((SearchTagView) aLambdaS602S0200000_26.l1).setBitmap(bitmap);
        ((Function1) aLambdaS602S0200000_26.l0).invoke(bitmap);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS602S0200000_26(C1202310hHe c1202310hHe, SearchAIInputEditBar searchAIInputEditBar, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1202310hHe;
        this.l1 = searchAIInputEditBar;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS602S0200000_26 aLambdaS602S0200000_26, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce("102191693", null, null);
        C0HAM.LJFF((FragmentActivity) aLambdaS602S0200000_26.l0);
        InterfaceC1214670hba interfaceC1214670hba = (InterfaceC1214670hba) aLambdaS602S0200000_26.l1;
        if (interfaceC1214670hba != null) {
            interfaceC1214670hba.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS602S0200000_26 aLambdaS602S0200000_26, Object obj, Object obj2) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        final boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        final HorizonSearchTagPresenter horizonSearchTagPresenter = (HorizonSearchTagPresenter) aLambdaS602S0200000_26.l1;
        final Function1 function1 = (Function1) aLambdaS602S0200000_26.l0;
        horizonSearchTagPresenter.LJJJI("pitaya", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum.HorizonSearchTagPresenter$startRaceForFindSameTag$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                function1.invoke(Boolean.valueOf(zBooleanValue));
                horizonSearchTagPresenter.LJJIJL(zBooleanValue, zBooleanValue2);
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS602S0200000_26 aLambdaS602S0200000_26, Object obj, Object obj2) {
        List list = (List) obj2;
        if (((Boolean) obj).booleanValue() && list != null && list.size() > 0) {
            ExtendAlbumV2Adapter extendAlbumV2Adapter = ((ExtendAlbumViewV2) aLambdaS602S0200000_26.l1).a;
            ((ArrayList) extendAlbumV2Adapter.b).clear();
            ((ArrayList) extendAlbumV2Adapter.b).addAll(list);
            extendAlbumV2Adapter.notifyDataSetChanged();
            ((Function0) aLambdaS602S0200000_26.l0).invoke();
        } else {
            ((ExtendAlbumViewV2) aLambdaS602S0200000_26.l1).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS602S0200000_26 aLambdaS602S0200000_26, Object obj, Object obj2) {
        IMarkdownTextView markdownTextView = (IMarkdownTextView) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(markdownTextView, "markdownTextView");
        ((AiTextMarkdownControlPresenter) aLambdaS602S0200000_26.l1).f11999t.invoke(markdownTextView, Boolean.valueOf(zBooleanValue));
        Function0 function0 = (Function0) aLambdaS602S0200000_26.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS602S0200000_26 aLambdaS602S0200000_26, Object obj, Object obj2) {
        if (((Number) obj2).intValue() == 3) {
            ((SearchAiNetDelegateModule) aLambdaS602S0200000_26.l1).d.LJIIIIZZ(new C1200340hET(AiRequestState.CANCEL, (AiCardClientDataHolder) aLambdaS602S0200000_26.l0, null, 4));
        } else {
            ((SearchAiNetDelegateModule) aLambdaS602S0200000_26.l1).d.LJIIIIZZ(new C1200340hET(AiRequestState.ERROR, (AiCardClientDataHolder) aLambdaS602S0200000_26.l0, null, 4));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS602S0200000_26 aLambdaS602S0200000_26, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        if (C776220UQf.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce("107843842", null, null);
        }
        C0HAM.LJFF((FragmentActivity) aLambdaS602S0200000_26.l0);
        InterfaceC1201340hG5 interfaceC1201340hG5 = (InterfaceC1201340hG5) aLambdaS602S0200000_26.l1;
        if (interfaceC1201340hG5 != null) {
            interfaceC1201340hG5.LIZJ(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS602S0200000_26(SearchAiNetDelegateModule searchAiNetDelegateModule, AiCardClientDataHolder aiCardClientDataHolder, int i) {
        super(2);
        this.$t = i;
        this.l1 = searchAiNetDelegateModule;
        this.l0 = aiCardClientDataHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS602S0200000_26 aLambdaS602S0200000_26, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        DuxPopoverMenuView duxPopoverMenuView = (DuxPopoverMenuView) aLambdaS602S0200000_26.l1;
        duxPopoverMenuView.getClass();
        DuxPopoverLayout duxPopoverLayoutLIZIZ = DuxPopoverMenuView.LIZIZ(duxPopoverMenuView);
        if (duxPopoverLayoutLIZIZ != null) {
            int i = C1076250e0K.LIZ[((PopoverMenuLinearLayout) aLambdaS602S0200000_26.l0).getIndexPos().ordinal()];
            if (i == 1 ? duxPopoverLayoutLIZIZ.n == 0 : !(i == 2 ? duxPopoverLayoutLIZIZ.n != 3 : i != 3)) {
                if (zBooleanValue) {
                    if (duxPopoverLayoutLIZIZ.j == null) {
                        Paint paint = new Paint();
                        duxPopoverLayoutLIZIZ.j = paint;
                        paint.setStyle(Paint.Style.FILL);
                        Paint paint2 = duxPopoverLayoutLIZIZ.j;
                        if (paint2 != null) {
                            paint2.setStrokeCap(Paint.Cap.BUTT);
                        }
                        Paint paint3 = duxPopoverLayoutLIZIZ.j;
                        if (paint3 != null) {
                            paint3.setStrokeJoin(Paint.Join.MITER);
                        }
                        Paint paint4 = duxPopoverLayoutLIZIZ.j;
                        if (paint4 != null) {
                            paint4.setAntiAlias(true);
                        }
                    }
                    Paint paint5 = duxPopoverLayoutLIZIZ.j;
                    if (paint5 != null) {
                        paint5.setColor(iIntValue);
                    }
                } else {
                    Paint paint6 = duxPopoverLayoutLIZIZ.j;
                    if (paint6 != null) {
                        paint6.setColor(0);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS602S0200000_26(HorizonSearchTagPresenter horizonSearchTagPresenter, HorizonSearchTagPresenter horizonSearchTagPresenter2, Function1<? super Boolean, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = horizonSearchTagPresenter;
        this.l0 = horizonSearchTagPresenter2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS602S0200000_26 r11, java.lang.Object r12, java.lang.Object r13) {
        /*
            com.bytedance.dux.tabs.DuxTabLayout$Tab r12 = (com.bytedance.dux.tabs.DuxTabLayout.Tab) r12
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r1 = r13.booleanValue()
            java.lang.String r0 = "tab"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            if (r1 == 0) goto L89
            java.lang.Object r1 = r11.l1
            com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.module.DPPC2FeedViewPagerPresenter r1 = (com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.module.DPPC2FeedViewPagerPresenter) r1
            java.lang.CharSequence r0 = r12.LIZJ
            java.lang.String r6 = java.lang.String.valueOf(r0)
            java.lang.Object r5 = r11.l0
            com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams r5 = (com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams) r5
            r1.getClass()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            if (r0 == 0) goto L8e
            java.util.List<java.lang.String> r0 = r0.relatedSuggestWord
            if (r0 == 0) goto L8e
            int r1 = r0.indexOf(r6)
            r0 = -1
            if (r1 != r0) goto L8f
            r4 = 1
        L32:
            java.lang.String r7 = "dual_scene_ai_search_keyword_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "recommend_page"
            r3.appendParam(r1, r0)
            java.lang.String r1 = "previous_page"
            java.lang.String r0 = r5.LJJII()
            r3.appendParam(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            r2 = 0
            if (r0 == 0) goto L8c
            java.lang.String r1 = r0.getAid()
        L53:
            java.lang.String r0 = "group_id"
            r3.appendParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            if (r0 == 0) goto L62
            java.lang.String r2 = r0.getAuthorUid()
        L62:
            java.lang.String r0 = "author_id"
            r3.appendParam(r0, r2)
            java.lang.String r0 = "key_word"
            r3.appendParam(r0, r6)
            java.lang.String r0 = "key_word_num"
            r3.appendParam(r0, r4)
            java.lang.String r1 = r5.d
            java.lang.String r0 = "enter_method"
            r3.appendParam(r0, r1)
            java.util.Map r8 = r3.builder()
            java.lang.String r9 = "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.module.DPPC2FeedViewPagerPresenter"
            java.lang.String r10 = "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.module.DPPC2FeedViewPagerPresenter"
            java.lang.String r11 = "emitKeywordShowEvent"
            java.lang.String r12 = "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/detail_page_panel/model/DetailPagePanelParams;)V"
            java.lang.String r13 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
        L89:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L8c:
            r1 = r2
            goto L53
        L8e:
            r1 = 0
        L8f:
            int r4 = r1 + 2
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS602S0200000_26.invoke$3(kotlin.jvm.internal.ALambdaS602S0200000_26, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS602S0200000_26 aLambdaS602S0200000_26, Object obj, Object obj2) {
        AbstractC1082920eB5 abstractC1082920eB5;
        C1084170eD6 c1084170eD6;
        SharePackage sharePackageLIZIZ;
        Bundle extras;
        Bitmap bitmap = (Bitmap) obj;
        DoubleBallLoadingDialog doubleBallLoadingDialog = ((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).g;
        if (doubleBallLoadingDialog != null && doubleBallLoadingDialog.isCancel()) {
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
        } else if (bitmap == null) {
            DoubleBallLoadingDialog doubleBallLoadingDialog2 = ((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).g;
            if (doubleBallLoadingDialog2 != null) {
                doubleBallLoadingDialog2.dismiss();
            }
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, ((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).Z().getActivity(), ((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).Z().getActivity().getString(R.string.__res_0x7f117834), null, null, 0, false, null, false, 252, null);
        } else {
            AbstractC1069060doj abstractC1069060doj = ((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).a0().l;
            if (abstractC1069060doj != null && (sharePackageLIZIZ = abstractC1069060doj.LIZIZ()) != null && (extras = sharePackageLIZIZ.getExtras()) != null) {
                ((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).getClass();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                extras.putByteArray("bitmap_key", byteArray);
            }
            boolean zBooleanValue = ((Boolean) ((Function0) aLambdaS602S0200000_26.l0).invoke()).booleanValue();
            AbstractC1069060doj abstractC1069060doj2 = ((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).a0().l;
            if (abstractC1069060doj2 instanceof AbstractC1082920eB5) {
                abstractC1082920eB5 = (AbstractC1082920eB5) abstractC1069060doj2;
            } else {
                abstractC1082920eB5 = null;
            }
            DoubleBallLoadingDialog doubleBallLoadingDialog3 = ((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).g;
            if (doubleBallLoadingDialog3 != null) {
                doubleBallLoadingDialog3.dismiss();
            }
            if (abstractC1082920eB5 != null && (c1084170eD6 = abstractC1082920eB5.LJI) != null) {
                c1084170eD6.LIZ(((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).d, zBooleanValue);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS602S0200000_26 aLambdaS602S0200000_26, Object obj, Object obj2) {
        AbstractC1082920eB5 abstractC1082920eB5;
        C1084170eD6 c1084170eD6;
        SharePackage sharePackageLIZIZ;
        Bundle extras;
        Bitmap bitmap = (Bitmap) obj;
        DoubleBallLoadingDialog doubleBallLoadingDialog = ((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).g;
        if (doubleBallLoadingDialog != null && doubleBallLoadingDialog.isCancel()) {
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
        } else if (bitmap == null) {
            DoubleBallLoadingDialog doubleBallLoadingDialog2 = ((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).g;
            if (doubleBallLoadingDialog2 != null) {
                doubleBallLoadingDialog2.dismiss();
            }
            SearchAiWebShareQrCodeParams.Companion.getClass();
            SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, ((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).Z().getActivity(), ((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).Z().getActivity().getString(R.string.__res_0x7f117834), null, null, 0, false, null, false, 252, null);
        } else {
            AbstractC1069060doj abstractC1069060doj = ((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).a0().l;
            if (abstractC1069060doj != null && (sharePackageLIZIZ = abstractC1069060doj.LIZIZ()) != null && (extras = sharePackageLIZIZ.getExtras()) != null) {
                ((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).getClass();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                extras.putByteArray("bitmap_key", byteArray);
            }
            boolean zBooleanValue = ((Boolean) ((Function0) aLambdaS602S0200000_26.l0).invoke()).booleanValue();
            AbstractC1069060doj abstractC1069060doj2 = ((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).a0().l;
            if (abstractC1069060doj2 instanceof AbstractC1082920eB5) {
                abstractC1082920eB5 = (AbstractC1082920eB5) abstractC1069060doj2;
            } else {
                abstractC1082920eB5 = null;
            }
            DoubleBallLoadingDialog doubleBallLoadingDialog3 = ((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).g;
            if (doubleBallLoadingDialog3 != null) {
                doubleBallLoadingDialog3.dismiss();
            }
            if (abstractC1082920eB5 != null && (c1084170eD6 = abstractC1082920eB5.LJI) != null) {
                c1084170eD6.LIZ(((SearchAiShareQrChannelPresenter) aLambdaS602S0200000_26.l1).d, zBooleanValue);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS602S0200000_26(AiTextMarkdownControlPresenter aiTextMarkdownControlPresenter, AiTextMarkdownControlPresenter<Object> aiTextMarkdownControlPresenter2, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l1 = aiTextMarkdownControlPresenter;
        this.l0 = aiTextMarkdownControlPresenter2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS602S0200000_26 aLambdaS602S0200000_26, Object obj, Object obj2) {
        String str;
        boolean z;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        C0CVW c0cvw;
        SearchAiViewModel searchAiViewModelLJIIJ;
        int iIntValue = ((Number) obj).intValue();
        C0CVW newUserSecondPage = (C0CVW) obj2;
        Intrinsics.checkNotNullParameter(newUserSecondPage, "newUserSecondPage");
        String str9 = newUserSecondPage.LIZ;
        C1202330hHg c1202330hHg = ((C1202310hHe) aLambdaS602S0200000_26.l0).LJIIIZ;
        String str10 = "";
        if (c1202330hHg == null || (str = c1202330hHg.LJFF) == null) {
            str = "";
        }
        Type type = Type.Text;
        SearchAIInputEditBar searchAIInputEditBar = (SearchAIInputEditBar) aLambdaS602S0200000_26.l1;
        searchAIInputEditBar.getClass();
        C1201570hGS c1201570hGSLIZ = C0KIM.LIZ(searchAIInputEditBar.LJI);
        if (c1201570hGSLIZ != null) {
            z = false;
            c1201570hGSLIZ.Yk1(new C1197360h9f(str9, str, type, null, null, null, null, null, false, null, false, null, 3832), false, true);
        } else {
            z = false;
        }
        ((SearchAIInputEditBar) aLambdaS602S0200000_26.l1).LJIIZILJ();
        ((SearchAIInputEditBar) aLambdaS602S0200000_26.l1).LJIJ(true);
        SearchAIInputEditBar searchAIInputEditBar2 = (SearchAIInputEditBar) aLambdaS602S0200000_26.l1;
        searchAIInputEditBar2.LJJIJ = true;
        InputMode inputMode = searchAIInputEditBar2.LJJJJJ;
        if (inputMode != null && inputMode == InputMode.VOICE && (searchAiViewModelLJIIJ = searchAIInputEditBar2.LJIIJ()) != null) {
            searchAiViewModelLJIIJ.el1(inputMode, z);
        }
        C1202310hHe searchAiAcrosticPoemInfo = (C1202310hHe) aLambdaS602S0200000_26.l0;
        Intrinsics.checkNotNullParameter(searchAiAcrosticPoemInfo, "searchAiAcrosticPoemInfo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("btm", "a1128.b91781.c536179");
        C1202330hHg c1202330hHg2 = searchAiAcrosticPoemInfo.LJIIIZ;
        if (c1202330hHg2 == null || (str2 = c1202330hHg2.LIZ) == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_group_id", str2);
        C1202330hHg c1202330hHg3 = searchAiAcrosticPoemInfo.LJIIIZ;
        if (c1202330hHg3 == null || (str3 = c1202330hHg3.LIZIZ) == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", str3);
        C1202330hHg c1202330hHg4 = searchAiAcrosticPoemInfo.LJIIIZ;
        if (c1202330hHg4 == null || (str4 = c1202330hHg4.LIZJ) == null) {
            str4 = "";
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", str4);
        C1202330hHg c1202330hHg5 = searchAiAcrosticPoemInfo.LJIIIZ;
        if (c1202330hHg5 == null || (str5 = c1202330hHg5.LIZLLL) == null) {
            str5 = "";
        }
        eventMapBuilderNewBuilder.appendParam("search_position", str5);
        C1202330hHg c1202330hHg6 = searchAiAcrosticPoemInfo.LJIIIZ;
        if (c1202330hHg6 == null || (str6 = c1202330hHg6.LJFF) == null) {
            str6 = "";
        }
        eventMapBuilderNewBuilder.appendParam("words_source", str6);
        List<C0CVW> list = searchAiAcrosticPoemInfo.LJIIIIZZ;
        if (list == null || (c0cvw = (C0CVW) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue)) == null || (str7 = c0cvw.LIZ) == null) {
            str7 = "";
        }
        eventMapBuilderNewBuilder.appendParam("words_content", str7);
        eventMapBuilderNewBuilder.appendParam("words_position", String.valueOf(iIntValue));
        C1202330hHg c1202330hHg7 = searchAiAcrosticPoemInfo.LJIIIZ;
        if (c1202330hHg7 != null && (str8 = c1202330hHg7.LJI) != null) {
            str10 = str8;
        }
        eventMapBuilderNewBuilder.appendParam("trending_name", str10);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiSearchNewUserSecondPageEvent", "com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiSearchNewUserSecondPageEvent", "mobClickItem", "(Lcom/ss/android/ugc/aweme/search/component/ui/data/SearchAiAcrosticPoemInfo;I)V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS602S0200000_26(SearchAiShareQrChannelPresenter searchAiShareQrChannelPresenter, SearchAiShareQrChannelPresenter searchAiShareQrChannelPresenter2, Function0<Boolean> function0) {
        super(2);
        this.$t = function0;
        this.l1 = searchAiShareQrChannelPresenter;
        this.l0 = searchAiShareQrChannelPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS602S0200000_26(SearchTagView searchTagView, SearchTagView searchTagView2, Function1<? super Bitmap, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = searchTagView;
        this.l0 = searchTagView2;
    }
}
