package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C0FWZ;
import X.C1120920fAN;
import X.C1320804zT;
import X.C1740710vI2;
import X.C1835430xko;
import X.C1838770xqC;
import X.C1839270xr0;
import X.C1857020yJd;
import X.C1857030yJe;
import X.C1857040yJf;
import X.C1857050yJg;
import X.C1866710yZG;
import X.C1900090zR6;
import X.C205096157b;
import X.InterfaceC1833140xh7;
import X.InterfaceC1847080y3b;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS45S0100000_8;
import Y.ACListenerS53S0100000_16;
import Y.ACallableS423S0100000_36;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.infra.view.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.AvatarType;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAvatarColorSelectView;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAvatarEditBottomDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAvatarEditText;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.views.RoundedRelativeLayout;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupAvatarEditBottomDialog extends BottomSheetDialogFragment implements WeakHandler.IHandler {
    public static final C0FWZ Companion = new C0FWZ();
    public static final float DIALOG_HEIGHT_MAX = (ScreenUtils.getScreenHeight(C1740710vI2.LIZJ()) * 90) / 100.0f;
    public InterfaceC1833140xh7 avatarHelper;
    public View bottomSheetContentView;
    public ImageButton clearBtn;
    public boolean clickFinish;
    public LinearLayout colorLayout;
    public Conversation conversation;
    public GroupAvatarEditText editText;
    public C1857040yJf groupAvatarMetaData;
    public boolean hasChangePic;
    public AvatarImageView imageAvatar;
    public GroupAvatarColorSelectView lastSelectColorView;
    public SmartAvatarBorderView selectAvatarView;
    public long startFinishTime;
    public long startUpdateTime;
    public long startUploadTime;
    public RoundedRelativeLayout textAvatarLayout;
    public DuxTextView textAvatarTextView;
    public ImTextTitleBar titleBar;
    public String filePath = "";
    public final Lazy avatarViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 343));
    public final String dir = new File(C1900090zR6.LJIIL(C1740710vI2.LIZJ()), "groupAvatar").getAbsolutePath();

    public final C1857030yJe getAvatarViewModel() {
        return (C1857030yJe) this.avatarViewModel$delegate.getValue();
    }

    private final void initEvent() {
        ImTextTitleBar imTextTitleBar = this.titleBar;
        GroupAvatarEditText groupAvatarEditText = null;
        if (imTextTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            imTextTitleBar = null;
        }
        imTextTitleBar.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0yJb
            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                KeyboardUtils.dismissKeyboard(this.LIZ.getView());
                this.LIZ.dismiss();
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
                String str;
                if (!this.LIZ.canClickFinish()) {
                    return;
                }
                ImTextTitleBar imTextTitleBar2 = this.LIZ.titleBar;
                String conversationId = null;
                if (imTextTitleBar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                    imTextTitleBar2 = null;
                }
                if (C1373505Ja.LIZIZ(imTextTitleBar2.getRightView(), 1000L)) {
                    return;
                }
                this.LIZ.startFinishTime = System.currentTimeMillis();
                GroupAvatarEditBottomDialog groupAvatarEditBottomDialog = this.LIZ;
                groupAvatarEditBottomDialog.clickFinish = true;
                LinearLayout linearLayout = groupAvatarEditBottomDialog.colorLayout;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("colorLayout");
                    linearLayout = null;
                }
                List<View> listLIZ = ViewExtensionKt.LIZ(linearLayout);
                GroupAvatarEditBottomDialog groupAvatarEditBottomDialog2 = this.LIZ;
                int i = 0;
                int i2 = 0;
                for (Object obj : listLIZ) {
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    View view = (View) obj;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAvatarColorSelectView");
                    if (Intrinsics.areEqual(((GroupAvatarColorSelectView) view).getColor(), groupAvatarEditBottomDialog2.getAvatarViewModel().c.getValue())) {
                        i2 = i3;
                    }
                    i = i3;
                }
                String strLJJJI = ConversationExtKt.LJJJI(this.LIZ.conversation);
                String strLJJJJ = ConversationExtKt.LJJJJ(this.LIZ.conversation);
                Conversation conversation = this.LIZ.conversation;
                if (conversation != null) {
                    conversationId = conversation.getConversationId();
                }
                Integer value = this.LIZ.getAvatarViewModel().a.getValue();
                int type = AvatarType.TEXT.getType();
                if (value != null && value.intValue() == type) {
                    str = "text";
                } else {
                    str = "pic";
                }
                C1848800y6N.LJIILJJIL(Integer.valueOf(i2), strLJJJI, strLJJJJ, conversationId, str);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (StringExtKt.isNotNullOrEmpty(this.LIZ.getAvatarViewModel().b.getValue())) {
                    this.LIZ.generatePictureAndUpLoad();
                    return;
                }
                C1857040yJf c1857040yJf = new C1857040yJf();
                c1857040yJf.LIZLLL(Integer.valueOf(AvatarType.PICTURE.getType()));
                linkedHashMap.put("a:public_group_avatar_meta", GsonUtil.LJIIJJI(c1857040yJf));
                String value2 = this.LIZ.getAvatarViewModel().d.getValue();
                C1835430xko c1835430xko = C1838770xqC.LIZ;
                final GroupAvatarEditBottomDialog groupAvatarEditBottomDialog3 = this.LIZ;
                Conversation conversation2 = groupAvatarEditBottomDialog3.conversation;
                IRequestListener2<Conversation> iRequestListener2 = new IRequestListener2<Conversation>() { // from class: X.0xjZ
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Object obj2) {
                        C1848800y6N.LJJJJL(System.currentTimeMillis() - groupAvatarEditBottomDialog3.startFinishTime, AvatarType.PICTURE.getType(), 0L, 0L, true);
                        groupAvatarEditBottomDialog3.dismiss();
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onFailure: ");
                        sb.append(iMError);
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                        C398470Fd4.LIZJ(groupAvatarEditBottomDialog3.getContext(), iMError, true);
                        C205096157b c205096157b = (C205096157b) C1866710yZG.LIZJ();
                        c205096157b.LJJIIZ("type", "update_fail");
                        c205096157b.LJJIIZ("errorMsg", String.valueOf(iMError));
                        ApmAgent.monitorEvent("im_avatar_upload_monitor", c205096157b.LJJIIZI(), null, null);
                        C1848800y6N.LJJJJL(System.currentTimeMillis() - groupAvatarEditBottomDialog3.startFinishTime, AvatarType.PICTURE.getType(), 0L, 0L, false);
                        groupAvatarEditBottomDialog3.dismiss();
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener2
                    public final void onSuccessWithInfo(Conversation conversation3, IMError iMError) {
                        String conversationId2;
                        Conversation conversation4 = conversation3;
                        C1833190xhC.LIZ(groupAvatarEditBottomDialog3.getContext(), iMError);
                        IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "updateGroupAvatarUrl onSuccess", null);
                        String value3 = RefreshFrom.CHANGE_AVATAR.getValue();
                        if (conversation4 != null) {
                            conversationId2 = conversation4.getConversationId();
                        } else {
                            conversationId2 = null;
                        }
                        EventBusWrapper.post(new C1830460xcn(value3, conversationId2, null));
                        C1848800y6N.LJJJJL(System.currentTimeMillis() - groupAvatarEditBottomDialog3.startFinishTime, AvatarType.PICTURE.getType(), 0L, 0L, true);
                        groupAvatarEditBottomDialog3.dismiss();
                    }
                };
                c1835430xko.getClass();
                C1835430xko.LIZJ(conversation2, value2, linkedHashMap, iRequestListener2);
            }
        });
        SmartAvatarBorderView smartAvatarBorderView = this.selectAvatarView;
        if (smartAvatarBorderView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectAvatarView");
            smartAvatarBorderView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarBorderView, new ACListenerS45S0100000_8(this, 38));
        ImageButton imageButton = this.clearBtn;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearBtn");
            imageButton = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageButton, new ACListenerS40S0100000_2(this, 2601));
        LinearLayout linearLayout = this.colorLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorLayout");
            linearLayout = null;
        }
        Iterator<T> it = ViewExtensionKt.LIZ(linearLayout).iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) it.next(), new ACListenerS53S0100000_16(this, 82));
        }
        GroupAvatarEditText groupAvatarEditText2 = this.editText;
        if (groupAvatarEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editText");
        } else {
            groupAvatarEditText = groupAvatarEditText2;
        }
        groupAvatarEditText.addTextChangedListener(new TextWatcher() { // from class: X.0yJc
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                GroupAvatarEditText groupAvatarEditText3 = this.a.editText;
                GroupAvatarEditText groupAvatarEditText4 = null;
                if (groupAvatarEditText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editText");
                    groupAvatarEditText3 = null;
                }
                Editable text = groupAvatarEditText3.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                C1857050yJg c1857050yJgLIZIZ = C1857020yJd.LIZIZ(text.toString());
                if (!TextUtils.equals(c1857050yJgLIZIZ.LIZ, text.toString())) {
                    int selectionEnd = Selection.getSelectionEnd(text);
                    String str = c1857050yJgLIZIZ.LIZ;
                    GroupAvatarEditText groupAvatarEditText5 = this.a.editText;
                    if (groupAvatarEditText5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editText");
                        groupAvatarEditText5 = null;
                    }
                    groupAvatarEditText5.setText(str);
                    GroupAvatarEditText groupAvatarEditText6 = this.a.editText;
                    if (groupAvatarEditText6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editText");
                    } else {
                        groupAvatarEditText4 = groupAvatarEditText6;
                    }
                    Editable text2 = groupAvatarEditText4.getText();
                    Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                    if (selectionEnd > text2.length()) {
                        selectionEnd = text2.length();
                    }
                    Selection.setSelection(text2, selectionEnd);
                    return;
                }
                Integer value = this.a.getAvatarViewModel().a.getValue();
                int type = AvatarType.PICTURE.getType();
                if (value != null && value.intValue() == type && c1857050yJgLIZIZ.LIZ.length() <= 0) {
                    return;
                }
                this.a.getAvatarViewModel().b.setValue(c1857050yJgLIZIZ.LIZ);
            }
        });
    }

    private final void initObserver() {
        getAvatarViewModel().c.observe(this, new C1320804zT(new ALambdaS920S0100000_36(this, 196)));
        getAvatarViewModel().b.observe(this, new C1320804zT(new ALambdaS920S0100000_36(this, 197)));
        getAvatarViewModel().d.observe(this, new C1320804zT(new ALambdaS920S0100000_36(this, 198)));
        getAvatarViewModel().e.observe(this, new C1320804zT(new ALambdaS920S0100000_36(this, 199)));
    }

    public final boolean canClickFinish() {
        Integer numLIZIZ;
        String strLIZJ;
        Integer value = getAvatarViewModel().a.getValue();
        int type = AvatarType.TEXT.getType();
        if (value != null && value.intValue() == type) {
            C1857040yJf c1857040yJf = this.groupAvatarMetaData;
            GroupAvatarEditText groupAvatarEditText = null;
            if (c1857040yJf != null) {
                numLIZIZ = c1857040yJf.LIZIZ();
            } else {
                numLIZIZ = null;
            }
            C1857040yJf c1857040yJf2 = this.groupAvatarMetaData;
            if (c1857040yJf2 != null) {
                strLIZJ = c1857040yJf2.LIZJ();
            } else {
                strLIZJ = null;
            }
            GroupAvatarEditText groupAvatarEditText2 = this.editText;
            if (groupAvatarEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
            } else {
                groupAvatarEditText = groupAvatarEditText2;
            }
            String string = groupAvatarEditText.getText().toString();
            Integer value2 = getAvatarViewModel().c.getValue();
            if (string.length() > 0) {
                if (Intrinsics.areEqual(numLIZIZ, value2) && Intrinsics.areEqual(strLIZJ, string)) {
                    return false;
                }
            } else {
                return false;
            }
        } else {
            int type2 = AvatarType.PICTURE.getType();
            if (value != null && value.intValue() == type2) {
                return this.hasChangePic;
            }
        }
        return true;
    }

    public final void generatePictureAndUpLoad() {
        RoundedRelativeLayout roundedRelativeLayout = this.textAvatarLayout;
        InterfaceC1833140xh7 interfaceC1833140xh7 = null;
        if (roundedRelativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textAvatarLayout");
            roundedRelativeLayout = null;
        }
        int width = roundedRelativeLayout.getWidth();
        RoundedRelativeLayout roundedRelativeLayout2 = this.textAvatarLayout;
        if (roundedRelativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textAvatarLayout");
            roundedRelativeLayout2 = null;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, roundedRelativeLayout2.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        RoundedRelativeLayout roundedRelativeLayout3 = this.textAvatarLayout;
        if (roundedRelativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textAvatarLayout");
            roundedRelativeLayout3 = null;
        }
        roundedRelativeLayout3.draw(canvas);
        String str = this.dir;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.nanoTime());
        sb.append(".jpg");
        String absolutePath = new File(str, StringBuilderCache.release(sb)).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        this.filePath = absolutePath;
        File file = new File(this.filePath);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        } else {
            C1900090zR6.LJFF(this.dir);
        }
        C1120920fAN.LIZLLL(100, Bitmap.CompressFormat.PNG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, file);
        if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
        }
        this.startUploadTime = System.currentTimeMillis();
        InterfaceC1833140xh7 interfaceC1833140xh72 = this.avatarHelper;
        if (interfaceC1833140xh72 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarHelper");
        } else {
            interfaceC1833140xh7 = interfaceC1833140xh72;
        }
        interfaceC1833140xh7.LJJIII(this.filePath);
    }

    public final float getUnlargeTextSize(float f) {
        return f / C1839270xr0.LIZIZ.getBigFontScale();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0Fbo
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) throws Resources.NotFoundException {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                View view;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
                Resources resources;
                ViewParent parent;
                ViewGroup.LayoutParams layoutParams;
                Dialog dialog = dialogOnCreateDialog;
                if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                    GroupAvatarEditBottomDialog groupAvatarEditBottomDialog = this;
                    Object parent2 = viewFindViewById.getParent();
                    if (parent2 instanceof CoordinatorLayout) {
                        view = (View) parent2;
                    } else {
                        view = null;
                    }
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    if (bottomSheetBehaviorFrom != null) {
                        View view2 = groupAvatarEditBottomDialog.bottomSheetContentView;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetContentView");
                        } else {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.rmz);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                                GroupAvatarEditBottomDialog.Companion.getClass();
                                layoutParams.height = (int) GroupAvatarEditBottomDialog.DIALOG_HEIGHT_MAX;
                            }
                        }
                        GroupAvatarEditBottomDialog.Companion.getClass();
                        bottomSheetBehaviorFrom.setPeekHeight((int) GroupAvatarEditBottomDialog.DIALOG_HEIGHT_MAX);
                    }
                    if (view != null && (parent = view.getParent()) != null) {
                        parent.requestLayout();
                    }
                    Context context = groupAvatarEditBottomDialog.getContext();
                    if (context != null && (resources = context.getResources()) != null) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.transparent);
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = 0;
                    }
                    viewFindViewById.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                }
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            window.setStatusBarColor(0);
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0xiG
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismiss();
                    }
                    return true;
                }
                return false;
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        String string;
        String conversationId;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("conversation_id");
        } else {
            string = null;
        }
        outState.putString("conversation_id", string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSaveInstanceState: ");
        Conversation conversation = this.conversation;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        sb.append(conversationId);
        sb.append(", ");
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("conversation_id");
        }
        sb.append(string2);
        StringBuilderCache.release(sb);
    }

    private final void initView(View view) throws Resources.NotFoundException {
        Drawable drawable;
        Resources resources;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xnr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.selectAvatarView = (SmartAvatarBorderView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.heu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.editText = (GroupAvatarEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vv7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.titleBar = (ImTextTitleBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lfj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.imageAvatar = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_3_res_0x7f0aab65);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.textAvatarLayout = (RoundedRelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d75);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.colorLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_4_res_0x7f0aab66);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.textAvatarTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dtd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.clearBtn = (ImageButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rmz);
        SmartAvatarBorderView smartAvatarBorderView = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
            Context context = getContext();
            if (context != null && (resources = context.getResources()) != null) {
                drawable = resources.getDrawable(R.drawable.im_bottom_dialog_bg_panel_tone_radius_20);
            } else {
                drawable = null;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setBackground(drawable);
        }
        SmartAvatarBorderView smartAvatarBorderView2 = this.selectAvatarView;
        if (smartAvatarBorderView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectAvatarView");
            smartAvatarBorderView2 = null;
        }
        smartAvatarBorderView2.setActualImageResource(R.drawable.im_ic_group_avatar_select);
        SmartAvatarBorderView smartAvatarBorderView3 = this.selectAvatarView;
        if (smartAvatarBorderView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectAvatarView");
        } else {
            smartAvatarBorderView = smartAvatarBorderView3;
        }
        smartAvatarBorderView.setBorderWidth(3);
        smartAvatarBorderView.setBorderColor(R.color.__res_0x7f060123);
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartAvatarBorderView);
        frescoLoadParams.setCallerId("cause_GroupAvatarEditBottomDialog");
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    public final void setText(String str) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(str, "str");
        C1857050yJg c1857050yJgLIZIZ = C1857020yJd.LIZIZ(str);
        String content = c1857050yJgLIZIZ.LIZ;
        int i = c1857050yJgLIZIZ.LIZIZ;
        DuxTextView duxTextView = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4) {
                        Intrinsics.checkNotNullParameter(content, "content");
                        int iCharCount = 0;
                        int i2 = 0;
                        while (iCharCount < content.length()) {
                            int iCodePointAt = Character.codePointAt(content, iCharCount);
                            char cCharAt = content.charAt(iCharCount);
                            if (C1857020yJd.LIZJ(iCodePointAt)) {
                                iLIZ = 2;
                            } else {
                                iLIZ = C1857020yJd.LIZ(String.valueOf(cCharAt));
                            }
                            i2 += iLIZ;
                            iCharCount += Character.charCount(iCodePointAt);
                            if (i2 >= 4) {
                                break;
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        String strSubstring = content.substring(0, iCharCount);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        sb.append(strSubstring);
                        sb.append("\n");
                        String strSubstring2 = content.substring(iCharCount);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        sb.append(strSubstring2);
                        content = StringBuilderCache.release(sb);
                        DuxTextView duxTextView2 = this.textAvatarTextView;
                        if (duxTextView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textAvatarTextView");
                            duxTextView2 = null;
                        }
                        duxTextView2.setTextSize(getUnlargeTextSize(40.0f));
                    } else {
                        DuxTextView duxTextView3 = this.textAvatarTextView;
                        if (duxTextView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textAvatarTextView");
                            duxTextView3 = null;
                        }
                        duxTextView3.setTextSize(getUnlargeTextSize(46.0f));
                    }
                } else {
                    DuxTextView duxTextView4 = this.textAvatarTextView;
                    if (duxTextView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textAvatarTextView");
                        duxTextView4 = null;
                    }
                    duxTextView4.setTextSize(getUnlargeTextSize(70.0f));
                }
            } else {
                DuxTextView duxTextView5 = this.textAvatarTextView;
                if (duxTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textAvatarTextView");
                    duxTextView5 = null;
                }
                duxTextView5.setTextSize(getUnlargeTextSize(70.0f));
            }
        } else {
            DuxTextView duxTextView6 = this.textAvatarTextView;
            if (duxTextView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textAvatarTextView");
                duxTextView6 = null;
            }
            duxTextView6.setTextSize(getUnlargeTextSize(70.0f));
        }
        DuxTextView duxTextView7 = this.textAvatarTextView;
        if (duxTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textAvatarTextView");
        } else {
            duxTextView = duxTextView7;
        }
        duxTextView.setText(content);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initParams(android.os.Bundle r7) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAvatarEditBottomDialog.initParams(android.os.Bundle):void");
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        String str;
        if (message == null) {
            return;
        }
        Object obj = message.obj;
        String str2 = null;
        if (obj instanceof Exception) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("upload Fail: ");
            sb.append(message.obj);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            C205096157b c205096157b = (C205096157b) C1866710yZG.LIZJ();
            c205096157b.LJJIIZ("type", "upload_fail");
            c205096157b.LJJIIZ("errorMsg", String.valueOf(message.obj));
            ApmAgent.monitorEvent("im_avatar_upload_monitor", c205096157b.LJJIIZI(), null, null);
            return;
        }
        if (!(obj instanceof AvatarUri)) {
            return;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
        List<String> urlList = ((AvatarUri) obj).getUrlList();
        if (urlList == null || urlList.isEmpty()) {
            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "urlList is null or empty");
            C205096157b c205096157b2 = (C205096157b) C1866710yZG.LIZJ();
            c205096157b2.LJJIIZ("type", "null or empty");
            c205096157b2.LJJIIZ("errorMsg", "urlList is null or empty");
            ApmAgent.monitorEvent("im_avatar_upload_monitor", c205096157b2.LJJIIZI(), null, null);
        }
        if (!this.clickFinish) {
            this.hasChangePic = true;
            getAvatarViewModel().b.setValue(null);
            getAvatarViewModel().c.setValue(null);
            IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_SETTING;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("upload success url=");
            Object obj2 = message.obj;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
            List<String> urlList2 = ((AvatarUri) obj2).getUrlList();
            if (urlList2 != null) {
                str = urlList2.get(0);
            } else {
                str = null;
            }
            sb2.append(str);
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            MutableLiveData<String> mutableLiveData = getAvatarViewModel().d;
            Object obj3 = message.obj;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
            List<String> urlList3 = ((AvatarUri) obj3).getUrlList();
            if (urlList3 != null) {
                str2 = urlList3.get(0);
            }
            mutableLiveData.setValue(str2);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj4 = message.obj;
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
        C1857040yJf c1857040yJf = new C1857040yJf();
        c1857040yJf.LIZLLL(Integer.valueOf(AvatarType.TEXT.getType()));
        c1857040yJf.LJFF(getAvatarViewModel().b.getValue());
        c1857040yJf.LJ(getAvatarViewModel().c.getValue());
        ImTask.callInBackground("GroupAvatarEditBottomDialog_handleMsg", new ACallableS423S0100000_36(this, 7));
        linkedHashMap.put("a:public_group_avatar_meta", GsonUtil.LJIIJJI(c1857040yJf));
        this.startUpdateTime = System.currentTimeMillis();
        C1835430xko c1835430xko = C1838770xqC.LIZ;
        Conversation conversation = this.conversation;
        List<String> urlList4 = ((AvatarUri) obj4).getUrlList();
        if (urlList4 != null) {
            str2 = urlList4.get(0);
        }
        IRequestListener2<Conversation> iRequestListener2 = new IRequestListener2<Conversation>() { // from class: X.0xja
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj5) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.a.startFinishTime;
                int type = AvatarType.TEXT.getType();
                GroupAvatarEditBottomDialog groupAvatarEditBottomDialog = this.a;
                long j = groupAvatarEditBottomDialog.startUploadTime;
                C1848800y6N.LJJJJL(jCurrentTimeMillis, type, j - groupAvatarEditBottomDialog.startFinishTime, groupAvatarEditBottomDialog.startUpdateTime - j, true);
                this.a.dismiss();
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMModuleTag iMModuleTag3 = IMModuleTag.GROUP_SETTING;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onFailure: ");
                sb3.append(iMError);
                IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb3));
                C398470Fd4.LIZJ(this.a.getContext(), iMError, true);
                C205096157b c205096157b3 = (C205096157b) C1866710yZG.LIZJ();
                c205096157b3.LJJIIZ("type", "update_fail");
                c205096157b3.LJJIIZ("errorMsg", String.valueOf(iMError));
                ApmAgent.monitorEvent("im_avatar_upload_monitor", c205096157b3.LJJIIZI(), null, null);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.a.startFinishTime;
                int type = AvatarType.TEXT.getType();
                GroupAvatarEditBottomDialog groupAvatarEditBottomDialog = this.a;
                long j = groupAvatarEditBottomDialog.startUploadTime;
                C1848800y6N.LJJJJL(jCurrentTimeMillis, type, j - groupAvatarEditBottomDialog.startFinishTime, groupAvatarEditBottomDialog.startUpdateTime - j, false);
                this.a.dismiss();
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener2
            public final void onSuccessWithInfo(Conversation conversation2, IMError iMError) {
                String conversationId;
                Conversation conversation3 = conversation2;
                C1833190xhC.LIZ(this.a.getContext(), iMError);
                IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "updateGroupAvatarUrl onSuccess", null);
                String value = RefreshFrom.CHANGE_AVATAR.getValue();
                if (conversation3 != null) {
                    conversationId = conversation3.getConversationId();
                } else {
                    conversationId = null;
                }
                EventBusWrapper.post(new C1830460xcn(value, conversationId, null));
                long jCurrentTimeMillis = System.currentTimeMillis() - this.a.startFinishTime;
                int type = AvatarType.TEXT.getType();
                GroupAvatarEditBottomDialog groupAvatarEditBottomDialog = this.a;
                long j = groupAvatarEditBottomDialog.startUploadTime;
                C1848800y6N.LJJJJL(jCurrentTimeMillis, type, j - groupAvatarEditBottomDialog.startFinishTime, groupAvatarEditBottomDialog.startUpdateTime - j, true);
                this.a.dismiss();
            }
        };
        c1835430xko.getClass();
        C1835430xko.LIZJ(conversation, str2, linkedHashMap, iRequestListener2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        initEvent();
        initObserver();
        initParams(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1784, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.bottomSheetContentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
