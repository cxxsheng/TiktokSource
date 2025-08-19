package com.ss.android.ugc.aweme.sticker.common.text;

import X.AbstractC1331840keZ;
import X.C1665280tKN;
import X.C1667890tOa;
import X.C1DE0;
import X.C2242808jn;
import X.C2242908jo;
import X.C2256591DDy;
import X.InterfaceC1667030tNC;
import X.InterfaceC2219108fy;
import X.InterfaceC2256521DDr;
import Y.ACListenerS18S0200000_4;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.dialog.ViewPagerBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.HotspotInfoStruct;
import com.ss.ugc.aweme.TextInteractionStickerStruct;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes28.dex */
public final class TextBottomSheetDialogFragment extends ViewPagerBottomSheetDialogFragment implements InterfaceC2256521DDr {
    public static final C1667890tOa Companion = new C1667890tOa();
    public C2242808jn adapter;
    public InterfaceC1667030tNC dismissListener;
    public HashtagStruct hashTagInfo;
    public MentionStruct mentionInfo;
    public final InteractStickerParams param;
    public RecyclerView recyclerView;
    public View rootView;
    public ArrayList<TextInteractionStickerStruct> textStructListData;
    public String eventFrom = "";
    public String previousPage = "";
    public long groupId = -1;

    @JvmStatic
    public static final TextBottomSheetDialogFragment newInstance(ArrayList<TextInteractionStickerStruct> arrayList, InteractStickerParams interactStickerParams) {
        Companion.getClass();
        return C1667890tOa.LIZ(arrayList, interactStickerParams);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.dialog.ViewPagerBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sticker/common/text/TextBottomSheetDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.dialog.ViewPagerBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TextBottomSheetDialogFragment";
    }

    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        return true;
    }

    public final InterfaceC1667030tNC getDismissListener() {
        return this.dismissListener;
    }

    public final InteractStickerParams getParam() {
        return this.param;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, false, new C1DE0(0.0f, 12.0f, 0.0f, 12.0f), null, false, false, false, false, false, false, 4091);
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kkx);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vq4);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = 0;
            layoutParams2.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams2);
        }
    }

    public final void setDismissListener(InterfaceC1667030tNC interfaceC1667030tNC) {
        this.dismissListener = interfaceC1667030tNC;
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    public TextBottomSheetDialogFragment(InteractStickerParams interactStickerParams) {
        this.param = interactStickerParams;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        InterfaceC1667030tNC interfaceC1667030tNC = this.dismissListener;
        if (interfaceC1667030tNC != null) {
            interfaceC1667030tNC.onDismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.dialog.ViewPagerBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (PadCustomViewServiceImpl.LIZIZ().LJI()) {
            IPadCustomViewService iPadCustomViewServiceLIZIZ = PadCustomViewServiceImpl.LIZIZ();
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            return iPadCustomViewServiceLIZIZ.LJIIJ(this, context, getTheme());
        }
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNull(dialogOnCreateDialog);
        return dialogOnCreateDialog;
    }

    private final void mobHotSpotShow(HotspotInfoStruct hotspotInfoStruct) {
        if (hotspotInfoStruct == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.eventFrom);
        eventMapBuilderNewBuilder.appendParam("group_id", this.groupId);
        eventMapBuilderNewBuilder.appendParam("aweme_type", 0);
        eventMapBuilderNewBuilder.appendParam("is_text", 1);
        eventMapBuilderNewBuilder.appendParam("trending_topic", hotspotInfoStruct.hotspotText);
        eventMapBuilderNewBuilder.appendParam("action_type", "show");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_topic_fire", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.text.TextBottomSheetDialogFragment", "com.ss.android.ugc.aweme.sticker.common.text.TextBottomSheetDialogFragment", "mobHotSpotShow", "(Lcom/ss/ugc/aweme/HotspotInfoStruct;)V", "0");
    }

    public final void mobEnterHashtagDetail(HashtagStruct hashtagStruct) {
        String str;
        String str2;
        String str3;
        String str4;
        String hashtagId;
        C1665280tKN c1665280tKN;
        C1665280tKN c1665280tKN2;
        C1665280tKN c1665280tKN3;
        C1665280tKN c1665280tKN4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "tag_cell");
        InteractStickerParams interactStickerParams = this.param;
        String hashtagName = null;
        if (interactStickerParams != null && (c1665280tKN4 = interactStickerParams.LJIJI) != null) {
            str = c1665280tKN4.LIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        InteractStickerParams interactStickerParams2 = this.param;
        if (interactStickerParams2 != null && (c1665280tKN3 = interactStickerParams2.LJIJI) != null) {
            str2 = c1665280tKN3.LIZIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        InteractStickerParams interactStickerParams3 = this.param;
        if (interactStickerParams3 != null && (c1665280tKN2 = interactStickerParams3.LJIJI) != null) {
            str3 = c1665280tKN2.LIZJ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str3);
        InteractStickerParams interactStickerParams4 = this.param;
        if (interactStickerParams4 != null && (c1665280tKN = interactStickerParams4.LJIJI) != null) {
            str4 = c1665280tKN.LIZLLL;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", str4);
        if (hashtagStruct != null) {
            hashtagId = hashtagStruct.getHashtagId();
        } else {
            hashtagId = null;
        }
        eventMapBuilderNewBuilder.appendParam("tag_id", hashtagId);
        if (hashtagStruct != null) {
            hashtagName = hashtagStruct.getHashtagName();
        }
        eventMapBuilderNewBuilder.appendParam("tag_name", hashtagName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_tag_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.text.TextBottomSheetDialogFragment", "com.ss.android.ugc.aweme.sticker.common.text.TextBottomSheetDialogFragment", "mobEnterHashtagDetail", "(Lcom/ss/android/ugc/aweme/sticker/data/HashtagStruct;)V", "0");
    }

    public final void mobEnterHotSpotDetail(HotspotInfoStruct hotspotInfoStruct) {
        if (hotspotInfoStruct == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.eventFrom);
        eventMapBuilderNewBuilder.appendParam("group_id", this.groupId);
        eventMapBuilderNewBuilder.appendParam("aweme_type", 0);
        eventMapBuilderNewBuilder.appendParam("is_text", 1);
        eventMapBuilderNewBuilder.appendParam("trending_topic", hotspotInfoStruct.hotspotText);
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_topic_fire", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.text.TextBottomSheetDialogFragment", "com.ss.android.ugc.aweme.sticker.common.text.TextBottomSheetDialogFragment", "mobEnterHotSpotDetail", "(Lcom/ss/ugc/aweme/HotspotInfoStruct;)V", "0");
    }

    public final void mobEnterPersonalDetail(MentionStruct mentionStruct) {
        String str;
        String str2;
        String str3;
        String str4;
        C1665280tKN c1665280tKN;
        C1665280tKN c1665280tKN2;
        C1665280tKN c1665280tKN3;
        C1665280tKN c1665280tKN4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "at_cell");
        InteractStickerParams interactStickerParams = this.param;
        String userId = null;
        if (interactStickerParams != null && (c1665280tKN4 = interactStickerParams.LJIJI) != null) {
            str = c1665280tKN4.LIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        InteractStickerParams interactStickerParams2 = this.param;
        if (interactStickerParams2 != null && (c1665280tKN3 = interactStickerParams2.LJIJI) != null) {
            str2 = c1665280tKN3.LIZIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        InteractStickerParams interactStickerParams3 = this.param;
        if (interactStickerParams3 != null && (c1665280tKN2 = interactStickerParams3.LJIJI) != null) {
            str3 = c1665280tKN2.LIZJ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str3);
        InteractStickerParams interactStickerParams4 = this.param;
        if (interactStickerParams4 != null && (c1665280tKN = interactStickerParams4.LJIJI) != null) {
            str4 = c1665280tKN.LIZLLL;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", str4);
        if (mentionStruct != null) {
            userId = mentionStruct.getUserId();
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", userId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.text.TextBottomSheetDialogFragment", "com.ss.android.ugc.aweme.sticker.common.text.TextBottomSheetDialogFragment", "mobEnterPersonalDetail", "(Lcom/ss/android/ugc/aweme/sticker/data/MentionStruct;)V", "0");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        ArrayList<TextInteractionStickerStruct> arrayList;
        Serializable serializable2;
        MentionStruct mentionStruct;
        Serializable serializable3;
        String string;
        long j;
        String string2;
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f12091a);
        Bundle arguments = getArguments();
        HashtagStruct hashtagStruct = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("TextInteractionStickerStruct");
        } else {
            serializable = null;
        }
        if (serializable instanceof ArrayList) {
            arrayList = (ArrayList) serializable;
        } else {
            arrayList = null;
        }
        this.textStructListData = arrayList;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable2 = arguments2.getSerializable("MENTION");
        } else {
            serializable2 = null;
        }
        if (serializable2 instanceof MentionStruct) {
            mentionStruct = (MentionStruct) serializable2;
        } else {
            mentionStruct = null;
        }
        this.mentionInfo = mentionStruct;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            serializable3 = arguments3.getSerializable("HASh_TAG");
        } else {
            serializable3 = null;
        }
        if (serializable3 instanceof HashtagStruct) {
            hashtagStruct = (HashtagStruct) serializable3;
        }
        this.hashTagInfo = hashtagStruct;
        Bundle arguments4 = getArguments();
        String str = "";
        if (arguments4 == null || (string = arguments4.getString("EVENT_TYPE")) == null) {
            string = "";
        }
        this.eventFrom = string;
        Bundle arguments5 = getArguments();
        if (arguments5 != null && (string2 = arguments5.getString("PREVIOUS_PAGE")) != null) {
            str = string2;
        }
        this.previousPage = str;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            j = arguments6.getLong("GROUP_ID");
        } else {
            j = -1;
        }
        this.groupId = j;
    }

    @JvmStatic
    public static final TextBottomSheetDialogFragment newInstance(MentionStruct mentionStruct, InteractStickerParams interactStickerParams) {
        Companion.getClass();
        if (mentionStruct == null) {
            return null;
        }
        TextBottomSheetDialogFragment textBottomSheetDialogFragment = new TextBottomSheetDialogFragment(interactStickerParams);
        Bundle bundle = new Bundle();
        bundle.putSerializable("MENTION", mentionStruct);
        textBottomSheetDialogFragment.setArguments(bundle);
        return textBottomSheetDialogFragment;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            super.show(manager, str);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.tex.tex51", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final TextBottomSheetDialogFragment newInstance(HashtagStruct hashtagStruct, InteractStickerParams interactStickerParams) {
        Companion.getClass();
        if (hashtagStruct == null) {
            return null;
        }
        TextBottomSheetDialogFragment textBottomSheetDialogFragment = new TextBottomSheetDialogFragment(interactStickerParams);
        Bundle bundle = new Bundle();
        bundle.putSerializable("HASh_TAG", hashtagStruct);
        textBottomSheetDialogFragment.setArguments(bundle);
        return textBottomSheetDialogFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0tNL] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.08jn, androidx.recyclerview.widget.RecyclerView$Adapter] */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        C2242808jn c2242808jn;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final ?? r0 = new InterfaceC2219108fy() { // from class: X.0tNL
            @Override // X.InterfaceC2219108fy
            public final void LIZ(HotspotInfoStruct hotspotInfoStruct) {
                String str;
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.getContext(), "//hotspot/detail");
                String str2 = null;
                if (hotspotInfoStruct != null) {
                    str = hotspotInfoStruct.hotspotId;
                } else {
                    str = null;
                }
                smartRouteBuildRoute.withParam("sentence_id", str);
                if (hotspotInfoStruct != null) {
                    str2 = hotspotInfoStruct.hotspotText;
                }
                smartRouteBuildRoute.withParam("sentence", str2);
                smartRouteBuildRoute.withParam("enter_method", "trending_topic_fire");
                smartRouteBuildRoute.withParam("previous_page", this.LIZ.eventFrom);
                smartRouteBuildRoute.open();
                this.LIZ.dismiss();
                this.LIZ.mobEnterHotSpotDetail(hotspotInfoStruct);
            }

            @Override // X.InterfaceC2219108fy
            public final void LIZIZ(MentionStruct mentionStruct) {
                String userId;
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.getContext(), "//user/profile");
                String secUid = null;
                if (mentionStruct != null) {
                    userId = mentionStruct.getUserId();
                } else {
                    userId = null;
                }
                smartRouteBuildRoute.withParam("uid", userId);
                if (mentionStruct != null) {
                    secUid = mentionStruct.getSecUid();
                }
                smartRouteBuildRoute.withParam("sec_user_id", secUid);
                smartRouteBuildRoute.open();
                this.LIZ.mobEnterPersonalDetail(mentionStruct);
                this.LIZ.dismiss();
            }

            @Override // X.InterfaceC2219108fy
            public final void LIZJ(HashtagStruct hashtagStruct) {
                String hashtagName;
                C1665280tKN c1665280tKN;
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.getContext(), "//challenge/detail");
                String str = null;
                if (hashtagStruct != null) {
                    hashtagName = hashtagStruct.getHashtagName();
                } else {
                    hashtagName = null;
                }
                smartRouteBuildRoute.withParam("id", hashtagName);
                InteractStickerParams param = this.LIZ.getParam();
                if (param != null && (c1665280tKN = param.LJIJI) != null) {
                    str = c1665280tKN.LIZ;
                }
                smartRouteBuildRoute.withParam("extra_challenge_from", str);
                smartRouteBuildRoute.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_CHALLENGE_TYPE", 0);
                smartRouteBuildRoute.withParam("extra_challenge_is_hashtag", true);
                smartRouteBuildRoute.open(0);
                this.LIZ.mobEnterHashtagDetail(hashtagStruct);
                this.LIZ.dismiss();
            }
        };
        ?? r1 = new AbstractC1331840keZ<C2242908jo>(r0) { // from class: X.08jn
            public final InterfaceC2219108fy B;

            {
                this.B = r0;
            }

            @Override // X.AbstractC1331840keZ
            public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d449b, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C2219208fz(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.B);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v43, types: [T, com.ss.android.ugc.aweme.sticker.data.HashtagStruct] */
            /* JADX WARN: Type inference failed for: r0v45, types: [T, com.ss.android.ugc.aweme.sticker.data.HashtagStruct] */
            /* JADX WARN: Type inference failed for: r0v47, types: [T, com.ss.android.ugc.aweme.sticker.data.MentionStruct] */
            /* JADX WARN: Type inference failed for: r0v5, types: [T, com.ss.android.ugc.aweme.sticker.data.MentionStruct] */
            @Override // X.AbstractC1331840keZ
            public final void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) {
                TextInteractionStickerStruct textInteractionStickerStruct;
                HotspotInfoStruct hotspotInfoStruct;
                Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.common.text.TextInteractViewHolder");
                C2219208fz c2219208fz = (C2219208fz) viewHolder;
                C2242908jo c2242908jo = (C2242908jo) this.mItems.get(i);
                c2219208fz.getClass();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                TextInteractionStickerStruct textInteractionStickerStruct2 = null;
                if (c2242908jo != null) {
                    textInteractionStickerStruct2 = c2242908jo.LIZ;
                }
                if (textInteractionStickerStruct2 != null) {
                    TextInteractionStickerStruct textInteractionStickerStruct3 = c2242908jo.LIZ;
                    if (textInteractionStickerStruct3.type == 1) {
                        objectRef.element = textInteractionStickerStruct3.mentionInfo;
                    }
                } else if (c2242908jo != null && c2242908jo.LIZIZ != null) {
                    objectRef.element = c2242908jo.LIZIZ;
                }
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                if (c2242908jo != null) {
                    if (c2242908jo.LIZ != null) {
                        TextInteractionStickerStruct textInteractionStickerStruct4 = c2242908jo.LIZ;
                        if (textInteractionStickerStruct4.type == 2) {
                            objectRef2.element = textInteractionStickerStruct4.hashtagInfo;
                        }
                    } else if (c2242908jo != null && c2242908jo.LIZJ != null) {
                        objectRef2.element = c2242908jo.LIZJ;
                    }
                }
                T t2 = objectRef.element;
                if (t2 != 0) {
                    FrescoHelper.LJIIJJI(((MentionStruct) t2).getAvatarThumb(), c2219208fz.b);
                    DmtTextView dmtTextView = c2219208fz.c;
                    String username = ((MentionStruct) objectRef.element).getUsername();
                    if (username == null) {
                        username = "";
                    }
                    dmtTextView.setText(username);
                    if (C1020003s3.LIZIZ(((MentionStruct) objectRef.element).getSignature())) {
                        c2219208fz.d.setVisibility(8);
                    } else {
                        c2219208fz.d.setVisibility(0);
                        c2219208fz.d.setText(((MentionStruct) objectRef.element).getSignature());
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2219208fz.itemView, new ACListenerS18S0200000_4(c2219208fz, objectRef, 332));
                    return;
                }
                if (objectRef2.element != 0) {
                    c2219208fz.b.setImageResource(R.drawable.__res_0x7f08262c);
                    c2219208fz.c.setText(((HashtagStruct) objectRef2.element).getHashtagName());
                    c2219208fz.d.setVisibility(8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2219208fz.itemView, new ACListenerS18S0200000_4(c2219208fz, objectRef2, 333));
                    return;
                }
                if (c2242908jo == null || (textInteractionStickerStruct = c2242908jo.LIZ) == null || textInteractionStickerStruct.type != 3 || (hotspotInfoStruct = c2242908jo.LIZ.hotspotInfo) == null) {
                    return;
                }
                c2219208fz.b.setImageResource(R.drawable.__res_0x7f08262d);
                c2219208fz.c.setText(hotspotInfoStruct.hotspotText);
                c2219208fz.d.setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2219208fz.itemView, new ACListenerS18S0200000_4(c2219208fz, hotspotInfoStruct, 334));
            }
        };
        this.adapter = r1;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != 0) {
            recyclerView.setAdapter(r1);
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        C2242808jn c2242808jn2 = this.adapter;
        if (c2242808jn2 != null) {
            c2242808jn2.setShowFooter(false);
        }
        if (this.textStructListData != null && (!r0.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C2242808jn c2242808jn3 = this.adapter;
            if (c2242808jn3 != null) {
                ArrayList<TextInteractionStickerStruct> arrayList = this.textStructListData;
                Intrinsics.checkNotNull(arrayList);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<TextInteractionStickerStruct> it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new C2242908jo(it.next(), null, null));
                }
                c2242808jn3.setData(arrayList2);
            }
            ArrayList<TextInteractionStickerStruct> arrayList3 = this.textStructListData;
            if (arrayList3 != null) {
                ArrayList arrayList4 = new ArrayList();
                Iterator<TextInteractionStickerStruct> it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    TextInteractionStickerStruct next = it2.next();
                    if (next.type == 3) {
                        arrayList4.add(next);
                    }
                }
                Iterator it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    mobHotSpotShow(((TextInteractionStickerStruct) it3.next()).hotspotInfo);
                }
                return;
            }
            return;
        }
        MentionStruct mentionStruct = this.mentionInfo;
        if (mentionStruct != null) {
            C2242808jn c2242808jn4 = this.adapter;
            if (c2242808jn4 != null) {
                c2242808jn4.setData(CollectionsKt__CollectionsJVMKt.listOf(new C2242908jo(null, mentionStruct, null)));
                return;
            }
            return;
        }
        HashtagStruct hashtagStruct = this.hashTagInfo;
        if (hashtagStruct == null || (c2242808jn = this.adapter) == null) {
            return;
        }
        c2242808jn.setData(CollectionsKt__CollectionsJVMKt.listOf(new C2242908jo(null, null, hashtagStruct)));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d44c5, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vq4);
        ArrayList<TextInteractionStickerStruct> arrayList = this.textStructListData;
        if ((arrayList != null && arrayList.size() == 1) || this.mentionInfo != null || this.hashTagInfo != null) {
            View view = this.rootView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view = null;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                marginLayoutParams.height = (int) UIUtils.dip2Px(context, 135.0f);
                View view2 = this.rootView;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
            }
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                layoutParams = recyclerView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                Context context2 = getContext();
                Intrinsics.checkNotNull(context2);
                marginLayoutParams2.height = (int) UIUtils.dip2Px(context2, 135.0f);
                RecyclerView recyclerView2 = this.recyclerView;
                if (recyclerView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, marginLayoutParams2);
                }
            }
        }
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return view3;
    }
}
