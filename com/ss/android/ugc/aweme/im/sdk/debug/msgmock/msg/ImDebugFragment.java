package com.ss.android.ugc.aweme.im.sdk.debug.msgmock.msg;

import X.C05DV;
import X.C06SB;
import X.C1294150jfm;
import X.C1294160jfn;
import X.C1844150xys;
import X.C1844160xyt;
import X.C813900VpZ;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS41S0100000_3;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.formatter.message.json.DefaultJsonFormatter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.debug.msgmock.msg.ImDebugFragment;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImDebugFragment<T> extends DialogFragment implements SceneInterface {
    public static final C1844160xyt Companion = new C1844160xyt();
    public static final String TAG = "UpdateFragment";
    public C813900VpZ adbBroadcastReceiver;
    public final Typeface boldText;
    public final float boldTextSize;
    public int curIndex;
    public Window curWindow;
    public C1844150xys debugConfigInfo;
    public List<Field> fields;
    public Button handleAddBtn;
    public Button handleCopyBtn;
    public C06SB<T> handleListener;
    public Button handleModifyBtn;
    public RecyclerView infoAddRv;
    public RecyclerView infoModifyRv;
    public TextView infoTv;
    public T message;
    public final Typeface normalText;
    public final float normalTextSize;
    public TextView tittleTv;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/debug/msgmock/msg/ImDebugFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ImDebugFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        unRegisterReceiver();
    }

    private final void unRegisterReceiver() {
        if (this.adbBroadcastReceiver != null) {
            Context context = getContext();
            if (context != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, this.adbBroadcastReceiver);
            }
            this.adbBroadcastReceiver = null;
        }
    }

    private final String formatByType() {
        Message message;
        T t2 = this.message;
        String str = "";
        if (t2 instanceof Message) {
            StringBuilder sb = new StringBuilder("");
            T t3 = this.message;
            Integer numValueOf = null;
            if (t3 instanceof Message) {
                message = (Message) t3;
            } else {
                message = null;
            }
            if (message != null) {
                try {
                    DefaultJsonFormatter defaultJsonFormatter = new DefaultJsonFormatter();
                    JsonObject jsonObject = new JsonObject();
                    Map<String, String> ext = message.getExt();
                    if (ext != null) {
                        for (Map.Entry<String, String> entry : ext.entrySet()) {
                            jsonObject.addProperty(entry.getKey(), entry.getValue());
                        }
                    }
                    JsonObject jsonObject2 = new JsonObject();
                    Map<String, String> localExt = message.getLocalExt();
                    if (localExt != null) {
                        for (Map.Entry<String, String> entry2 : localExt.entrySet()) {
                            jsonObject2.addProperty(entry2.getKey(), entry2.getValue());
                        }
                    }
                    int msgType = message.getMsgType();
                    BaseContent baseContent = (BaseContent) CommonExtKt.LJJJLZIJ(message, BaseContent.class);
                    if (baseContent != null) {
                        numValueOf = Integer.valueOf(baseContent.getType());
                    }
                    long msgId = message.getMsgId();
                    sb.append("-----------messageInfo-----------\n");
                    sb.append("msgType: " + msgType + " \n");
                    sb.append("aweType: " + numValueOf + " \n");
                    sb.append("msgId: " + msgId + " \n ");
                    sb.append("\n-----------content-------------\n");
                    sb.append(defaultJsonFormatter.LIZ(message.getContent()));
                    sb.append("\n-----------ext-----------------\n");
                    sb.append(defaultJsonFormatter.LIZ(FormatExtensionKtKt.toJSONString(jsonObject)));
                    sb.append("\n-----------localExt------------\n");
                    sb.append(defaultJsonFormatter.LIZ(FormatExtensionKtKt.toJSONString(jsonObject2)));
                    sb.append("\n-----------messageDetail-------\n");
                    List<String> list = C1294160jfn.LIZ;
                    String strLIZLLL = C1294150jfm.LIZLLL(GsonUtil.LJIIJJI(this.message));
                    if (strLIZLLL != null) {
                        str = strLIZLLL;
                    }
                    sb.append(str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.deb.msg5.ms.imd19", "forbty", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        List<String> list2 = C1294160jfn.LIZ;
        String strLIZLLL2 = C1294150jfm.LIZLLL(GsonUtil.LJIIJJI(t2));
        if (strLIZLLL2 == null) {
            return "";
        }
        return strLIZLLL2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0VpZ] */
    private final void registerReceiver(final RecyclerView recyclerView) {
        final Window window = this.curWindow;
        this.adbBroadcastReceiver = new BroadcastReceiver(window, recyclerView) { // from class: X.0VpZ
            public final Window LIZ;
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Intent intent) {
                String stringExtra;
                int length;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    if (intent != null) {
                        if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        stringExtra = intent.getStringExtra("message");
                    }
                    stringExtra = null;
                } else if (intent != null) {
                    stringExtra = intent.getStringExtra("message");
                } else {
                    stringExtra = null;
                }
                Window window2 = this.LIZ;
                if (window2 != null) {
                    View viewFindFocus = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2).findFocus();
                    if ((viewFindFocus instanceof EditText) && !TextUtils.isEmpty(stringExtra)) {
                        EditText editText = (EditText) viewFindFocus;
                        editText.setText(stringExtra);
                        if (stringExtra != null) {
                            length = stringExtra.length();
                        } else {
                            length = 0;
                        }
                        editText.setSelection(length);
                    }
                    ImDebugFragment.Companion.getClass();
                }
            }

            {
                Intrinsics.checkNotNullParameter(recyclerView, "rv");
                this.LIZ = window;
            }
        };
        Context context = getContext();
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this.adbBroadcastReceiver, new IntentFilter("im_data"));
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        this.curWindow = dialogOnCreateDialog.getWindow();
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setGravity(17);
        }
        return dialogOnCreateDialog;
    }

    private final RecyclerView initView(View view) {
        this.infoTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lve);
        this.infoAddRv = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ltn);
        this.infoModifyRv = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.luf);
        this.handleCopyBtn = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e68);
        this.handleModifyBtn = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rhk);
        this.handleAddBtn = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0x_res_0x7f0a0488);
        this.tittleTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._01j_res_0x7f0aafcf);
        RecyclerView recyclerView = this.infoModifyRv;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
        }
        C05DV c05dv = new C05DV(this.message, this.debugConfigInfo.LIZLLL);
        RecyclerView recyclerView2 = this.infoModifyRv;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c05dv);
        }
        List fields = CollectionsKt___CollectionsKt.toMutableList((Collection) this.fields);
        Intrinsics.checkNotNullParameter(fields, "fields");
        ((ArrayList) c05dv.c).clear();
        ((ArrayList) c05dv.c).addAll(fields);
        c05dv.notifyDataSetChanged();
        RecyclerView recyclerView3 = this.infoAddRv;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new LinearLayoutManager(view.getContext()));
        }
        C05DV c05dv2 = new C05DV(this.message, this.debugConfigInfo.LIZLLL);
        RecyclerView recyclerView4 = this.infoAddRv;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(c05dv2);
        }
        List fields2 = CollectionsKt___CollectionsKt.toMutableList((Collection) this.fields);
        Intrinsics.checkNotNullParameter(fields2, "fields");
        ((ArrayList) c05dv2.c).clear();
        ((ArrayList) c05dv2.c).addAll(fields2);
        c05dv2.notifyDataSetChanged();
        String byType = formatByType();
        TextView textView = this.infoTv;
        if (textView != null) {
            textView.setText(byType);
        }
        setContentView(this.curIndex);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fqk);
        if (textView2 != null) {
            textView2.setText(" < ");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS41S0100000_3(this, 351));
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fr__res_0x7f0a2991);
        if (textView3 != null) {
            textView3.setText(" > ");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS41S0100000_3(this, 352));
        }
        Button button = this.handleModifyBtn;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS17S0200000_3(this, c05dv, 74));
        }
        Button button2 = this.handleCopyBtn;
        if (button2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS41S0100000_3(this, 353));
        }
        Button button3 = this.handleAddBtn;
        if (button3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, new ACListenerS17S0200000_3(this, c05dv2, 75));
            return null;
        }
        return null;
    }

    public final void setContentView(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    RecyclerView recyclerView = this.infoAddRv;
                    if (recyclerView != null) {
                        recyclerView.setVisibility(0);
                    }
                    TextView textView = this.infoTv;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    RecyclerView recyclerView2 = this.infoModifyRv;
                    if (recyclerView2 != null) {
                        recyclerView2.setVisibility(8);
                    }
                    Button button = this.handleAddBtn;
                    if (button != null) {
                        button.setTypeface(this.boldText);
                    }
                    Button button2 = this.handleAddBtn;
                    if (button2 != null) {
                        button2.setTextSize(this.boldTextSize);
                    }
                    Button button3 = this.handleModifyBtn;
                    if (button3 != null) {
                        button3.setTypeface(this.normalText);
                    }
                    Button button4 = this.handleModifyBtn;
                    if (button4 != null) {
                        button4.setTextSize(this.normalTextSize);
                    }
                    Button button5 = this.handleCopyBtn;
                    if (button5 != null) {
                        button5.setTypeface(this.normalText);
                    }
                    Button button6 = this.handleCopyBtn;
                    if (button6 != null) {
                        button6.setTextSize(this.normalTextSize);
                    }
                    TextView textView2 = this.tittleTv;
                    if (textView2 != null) {
                        textView2.setText(this.debugConfigInfo.LIZJ);
                        return;
                    }
                    return;
                }
                return;
            }
            RecyclerView recyclerView3 = this.infoModifyRv;
            if (recyclerView3 != null) {
                recyclerView3.setVisibility(0);
            }
            TextView textView3 = this.infoTv;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            RecyclerView recyclerView4 = this.infoAddRv;
            if (recyclerView4 != null) {
                recyclerView4.setVisibility(8);
            }
            Button button7 = this.handleModifyBtn;
            if (button7 != null) {
                button7.setTypeface(this.boldText);
            }
            Button button8 = this.handleModifyBtn;
            if (button8 != null) {
                button8.setTextSize(this.boldTextSize);
            }
            Button button9 = this.handleCopyBtn;
            if (button9 != null) {
                button9.setTypeface(this.normalText);
            }
            Button button10 = this.handleCopyBtn;
            if (button10 != null) {
                button10.setTextSize(this.normalTextSize);
            }
            Button button11 = this.handleAddBtn;
            if (button11 != null) {
                button11.setTypeface(this.normalText);
            }
            Button button12 = this.handleAddBtn;
            if (button12 != null) {
                button12.setTextSize(this.normalTextSize);
            }
            TextView textView4 = this.tittleTv;
            if (textView4 == null) {
                return;
            }
            textView4.setText(this.debugConfigInfo.LIZIZ);
            return;
        }
        TextView textView5 = this.infoTv;
        if (textView5 != null) {
            textView5.setVisibility(0);
        }
        RecyclerView recyclerView5 = this.infoAddRv;
        if (recyclerView5 != null) {
            recyclerView5.setVisibility(8);
        }
        RecyclerView recyclerView6 = this.infoModifyRv;
        if (recyclerView6 != null) {
            recyclerView6.setVisibility(8);
        }
        Button button13 = this.handleCopyBtn;
        if (button13 != null) {
            button13.setTypeface(this.boldText);
        }
        Button button14 = this.handleCopyBtn;
        if (button14 != null) {
            button14.setTextSize(this.boldTextSize);
        }
        Button button15 = this.handleAddBtn;
        if (button15 != null) {
            button15.setTypeface(this.normalText);
        }
        Button button16 = this.handleAddBtn;
        if (button16 != null) {
            button16.setTextSize(this.normalTextSize);
        }
        Button button17 = this.handleModifyBtn;
        if (button17 != null) {
            button17.setTypeface(this.normalText);
        }
        Button button18 = this.handleModifyBtn;
        if (button18 != null) {
            button18.setTextSize(this.normalTextSize);
        }
        TextView textView6 = this.tittleTv;
        if (textView6 == null) {
            return;
        }
        textView6.setText(this.debugConfigInfo.LIZ);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1ba3, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        RecyclerView recyclerViewInitView = initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (recyclerViewInitView != null) {
            registerReceiver(recyclerViewInitView);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public ImDebugFragment(T t2, List<Field> fields, C1844150xys debugConfigInfo, C06SB<T> c06sb) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(debugConfigInfo, "debugConfigInfo");
        this.message = t2;
        this.fields = fields;
        this.debugConfigInfo = debugConfigInfo;
        this.handleListener = c06sb;
        this.boldText = Typeface.DEFAULT_BOLD;
        this.normalText = Typeface.DEFAULT;
        this.boldTextSize = 18.0f;
        this.normalTextSize = 15.0f;
    }
}
