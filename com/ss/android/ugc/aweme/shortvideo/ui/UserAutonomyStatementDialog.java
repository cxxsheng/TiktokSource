package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C747560TDz;
import X.C895903Vi;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDeclareData;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDeclareModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDeclareOption;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.creative.PublishDeclareItem;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS25S2000000_18;
import kotlin.jvm.internal.ALambdaS594S0200000_18;
import kotlin.jvm.internal.ALambdaS69S1000000_18;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class UserAutonomyStatementDialog extends BottomSheetDialogFragment {
    public static final Companion Companion = new Companion();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public C747560TDz adapter;
    public Function2<? super String, ? super String, Unit> confirmAction;
    public String enterFrom;
    public String optionString;
    public PublishDeclareModel publishDeclareModel;
    public BaseShortVideoContext shortVideoContext;

    @JvmStatic
    public static final UserAutonomyStatementDialog show(FragmentManager fragmentManager, BaseShortVideoContext baseShortVideoContext, PublishDeclareModel publishDeclareModel, String str, Function2<? super String, ? super String, Unit> function2) {
        Companion.getClass();
        return Companion.LIZ(fragmentManager, baseShortVideoContext, publishDeclareModel, str, function2);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1204e0);
        EventBusWrapper.register(this);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Subscribe
    public final void onJsBroadcastReceiver(C895903Vi broadCastEvent) {
        String strOptString;
        JSONObject jSONObject;
        String strOptString2;
        PublishDeclareData data;
        List<PublishDeclareOption> options;
        PublishDeclareModel publishDeclareModel;
        PublishDeclareData data2;
        List<PublishDeclareOption> options2;
        PublishModel publishModel;
        PublishDeclareItem publishDeclareItem;
        PublishModel publishModel2;
        PublishModel publishModel3;
        PublishDeclareItem publishDeclareItem2;
        PublishModel publishModel4;
        Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onJsBroacastReceiver ==> ");
        sb.append(broadCastEvent);
        sb.append(':');
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject2 = broadCastEvent.LIZIZ;
        Object obj = null;
        if (jSONObject2 != null) {
            strOptString = jSONObject2.optString("eventName");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "user_declaration_self_media") && (jSONObject = broadCastEvent.LIZIZ) != null && (strOptString2 = jSONObject.optString("data")) != null && strOptString2.length() != 0) {
            JSONObject jSONObject3 = new JSONObject(strOptString2);
            String strOptString3 = jSONObject3.optString("choose_value");
            PublishDeclareModel publishDeclareModel2 = this.publishDeclareModel;
            if (publishDeclareModel2 != null && (data = publishDeclareModel2.getData()) != null && (options = data.getOptions()) != null) {
                Iterator<T> it = options.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((PublishDeclareOption) next).getChooseValue(), strOptString3)) {
                        obj = next;
                        break;
                    }
                }
                PublishDeclareOption publishDeclareOption = (PublishDeclareOption) obj;
                if (publishDeclareOption != null && (publishDeclareModel = this.publishDeclareModel) != null && (data2 = publishDeclareModel.getData()) != null && (options2 = data2.getOptions()) != null) {
                    int iIndexOf = options2.indexOf(publishDeclareOption);
                    String str = "";
                    if (Intrinsics.areEqual(strOptString3, "self_shoot")) {
                        BaseShortVideoContext baseShortVideoContext = this.shortVideoContext;
                        if (baseShortVideoContext != null && (publishModel4 = baseShortVideoContext.getPublishModel()) != null) {
                            publishModel4.setPublishDeclare(strOptString2);
                        }
                        BaseShortVideoContext baseShortVideoContext2 = this.shortVideoContext;
                        if (baseShortVideoContext2 != null && (publishModel3 = baseShortVideoContext2.getPublishModel()) != null && (publishDeclareItem2 = publishModel3.getPublishDeclareItem()) != null && broadCastEvent.LIZIZ != null) {
                            publishDeclareItem2.setSelectedIndex(iIndexOf);
                            String strOptString4 = jSONObject3.optString("user_declare_time");
                            String strOptString5 = jSONObject3.optString("user_declare_place");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(publishDeclareOption.getText());
                            sb2.append(" · ");
                            sb2.append(strOptString4);
                            sb2.append(' ');
                            sb2.append(strOptString5);
                            publishDeclareItem2.setText(StringBuilderCache.release(sb2));
                            publishDeclareItem2.setChooseText(publishDeclareOption.getText());
                            String selectedIcon = publishDeclareOption.getSelectedIcon();
                            if (selectedIcon == null) {
                                selectedIcon = "";
                            }
                            publishDeclareItem2.setChooseIcon(selectedIcon);
                            String chooseText = publishDeclareItem2.getChooseText();
                            if (chooseText == null) {
                                chooseText = "";
                            }
                            String str2 = this.enterFrom;
                            if (str2 == null) {
                                str2 = "";
                            }
                            mobClickItem(chooseText, str2);
                            Function2<? super String, ? super String, Unit> function2 = this.confirmAction;
                            if (function2 != null) {
                                String text = publishDeclareItem2.getText();
                                Intrinsics.checkNotNull(text);
                                String selectedIcon2 = publishDeclareOption.getSelectedIcon();
                                if (selectedIcon2 != null) {
                                    str = selectedIcon2;
                                }
                                function2.invoke(text, str);
                            }
                            dismissAllowingStateLoss();
                            C747560TDz c747560TDz = this.adapter;
                            if (c747560TDz != null) {
                                c747560TDz.notifyDataSetChanged();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (!Intrinsics.areEqual(strOptString3, "from_net_v3")) {
                        return;
                    }
                    BaseShortVideoContext baseShortVideoContext3 = this.shortVideoContext;
                    if (baseShortVideoContext3 != null && (publishModel2 = baseShortVideoContext3.getPublishModel()) != null) {
                        publishModel2.setPublishDeclare(strOptString2);
                    }
                    BaseShortVideoContext baseShortVideoContext4 = this.shortVideoContext;
                    if (baseShortVideoContext4 == null || (publishModel = baseShortVideoContext4.getPublishModel()) == null || (publishDeclareItem = publishModel.getPublishDeclareItem()) == null || broadCastEvent.LIZIZ == null) {
                        return;
                    }
                    publishDeclareItem.setSelectedIndex(iIndexOf);
                    String strOptString6 = jSONObject3.optString("source");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(publishDeclareOption.getText());
                    sb3.append(" · ");
                    sb3.append(strOptString6);
                    publishDeclareItem.setText(StringBuilderCache.release(sb3));
                    publishDeclareItem.setChooseText(publishDeclareOption.getText());
                    String selectedIcon3 = publishDeclareOption.getSelectedIcon();
                    if (selectedIcon3 == null) {
                        selectedIcon3 = "";
                    }
                    publishDeclareItem.setChooseIcon(selectedIcon3);
                    String chooseText2 = publishDeclareItem.getChooseText();
                    if (chooseText2 == null) {
                        chooseText2 = "";
                    }
                    String str3 = this.enterFrom;
                    if (str3 == null) {
                        str3 = "";
                    }
                    mobClickItem(chooseText2, str3);
                    Function2<? super String, ? super String, Unit> function22 = this.confirmAction;
                    if (function22 != null) {
                        String text2 = publishDeclareItem.getText();
                        if (text2 == null) {
                            text2 = "";
                        }
                        String selectedIcon4 = publishDeclareOption.getSelectedIcon();
                        if (selectedIcon4 != null) {
                            str = selectedIcon4;
                        }
                        function22.invoke(text2, str);
                    }
                    dismissAllowingStateLoss();
                    C747560TDz c747560TDz2 = this.adapter;
                    if (c747560TDz2 == null) {
                        return;
                    }
                    c747560TDz2.notifyDataSetChanged();
                }
            }
        }
    }

    public final void mobClickItem(String str, String str2) {
        CreativeMonitorExperiment.LJII("post_user_declaration_option_second_click", new ALambdaS25S2000000_18(str, str2, 4));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        PublishDeclareData data;
        List<PublishDeclareOption> options;
        View viewFindViewById;
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            Context context = viewFindViewById.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f11234f);
            } else {
                string = null;
            }
            viewFindViewById.setContentDescription(string);
            viewFindViewById.setImportantForAccessibility(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3960));
        }
        BaseShortVideoContext baseShortVideoContext = this.shortVideoContext;
        if (baseShortVideoContext != null) {
            C747560TDz c747560TDz = new C747560TDz(baseShortVideoContext);
            PublishDeclareModel publishDeclareModel = this.publishDeclareModel;
            if (publishDeclareModel != null && (data = publishDeclareModel.getData()) != null && (options = data.getOptions()) != null) {
                baseShortVideoContext.getPublishModel();
                c747560TDz.b = options;
                c747560TDz.notifyDataSetChanged();
            }
            c747560TDz.c = new ALambdaS594S0200000_18(this, c747560TDz, 3);
            this.adapter = c747560TDz;
            ((RecyclerView) _$_findCachedViewById(R.id.u56)).setAdapter(this.adapter);
            ((RecyclerView) _$_findCachedViewById(R.id.u56)).setLayoutManager(new LinearLayoutManager(getContext()));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0bb8, viewGroup, false);
    }

    public static final class Companion {
        @JvmStatic
        public static UserAutonomyStatementDialog LIZ(FragmentManager fragmentManager, BaseShortVideoContext shortVideoContext, PublishDeclareModel publishDeclareModel, String selectFrom, Function2 confirmAction) {
            UserAutonomyStatementDialog userAutonomyStatementDialog;
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
            Intrinsics.checkNotNullParameter(publishDeclareModel, "publishDeclareModel");
            Intrinsics.checkNotNullParameter(selectFrom, "selectFrom");
            Intrinsics.checkNotNullParameter(confirmAction, "confirmAction");
            Fragment fragmentFindFragmentByTag = null;
            if (fragmentManager != null) {
                fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("UserAutonomyStatementDialog");
            }
            if (!(fragmentFindFragmentByTag instanceof UserAutonomyStatementDialog) || (userAutonomyStatementDialog = (UserAutonomyStatementDialog) fragmentFindFragmentByTag) == null) {
                Bundle bundle = new Bundle();
                userAutonomyStatementDialog = new UserAutonomyStatementDialog();
                userAutonomyStatementDialog.setArguments(bundle);
            }
            userAutonomyStatementDialog.shortVideoContext = shortVideoContext;
            userAutonomyStatementDialog.publishDeclareModel = publishDeclareModel;
            userAutonomyStatementDialog.confirmAction = confirmAction;
            userAutonomyStatementDialog.enterFrom = selectFrom;
            if (!userAutonomyStatementDialog.isAdded() && fragmentManager != null && !fragmentManager.isDestroyed()) {
                try {
                    userAutonomyStatementDialog.show(fragmentManager, "UserAutonomyStatementDialog");
                    CreativeMonitorExperiment.LJII("post_user_declaration_option", new ALambdaS69S1000000_18(selectFrom, 7));
                    return userAutonomyStatementDialog;
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.use75", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
                }
            }
            return userAutonomyStatementDialog;
        }
    }
}
