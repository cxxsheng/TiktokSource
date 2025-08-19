package com.tt.miniapp.component.nativeview.picker.wheel;

import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.model.AddressInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.model.PickerStyleConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IWheelView;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnCancelListener;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnMultiPickerOneWheelSelectedListener;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnWheelListener;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.onConfirmListener;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.tt.miniapp.address.LoadAddressTask;
import com.tt.miniapp.component.nativeview.picker.wheel.RegionOptions;
import com.tt.miniapp.offlinezip.OfflineZipManager;
import com.tt.miniapp.offlinezip.OnOfflineResourceCheckAvailableListener;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public class RegionPicker implements LoadAddressTask.LoadCallBack, IMultiPicker {
    public final Activity mActivity;
    public AddressInfo mHeads;
    public int mLastColumn = -2;
    public int mLastIndex = -2;
    public final RegionOptions.RegionLevel mLevel;
    public final AddressInfo[] mSelectedAddress;
    public String[] mSelectedStrings;
    public final IMultiPicker multiPicker;

    public AddressInfo[] getSelectedRegionArray() {
        return this.mSelectedAddress;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public List<List> getItems() {
        return this.multiPicker.getItems();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public List<IWheelView> getWheelViews() {
        return this.multiPicker.getWheelViews();
    }

    public void loadItems() {
        loadItem(0, 0, 0);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public void show() {
        this.multiPicker.show();
    }

    public boolean hasSelectedCity() {
        String[] strArr = this.mSelectedStrings;
        if (strArr != null && strArr.length >= 2) {
            return true;
        }
        return false;
    }

    public boolean hasSelectedDistrict() {
        String[] strArr = this.mSelectedStrings;
        if (strArr != null && strArr.length >= 3) {
            return true;
        }
        return false;
    }

    public boolean hasSelectedProvince() {
        String[] strArr = this.mSelectedStrings;
        if (strArr != null && strArr.length >= 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public void setItems(List list) {
        this.multiPicker.setItems(list);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public void setOnCancelListener(OnCancelListener onCancelListener) {
        this.multiPicker.setOnCancelListener(onCancelListener);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public void setOnConfirmListener(onConfirmListener onconfirmlistener) {
        this.multiPicker.setOnConfirmListener(onconfirmlistener);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.multiPicker.setOnDismissListener(onDismissListener);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public void setOnMultiPickerOneWheelSelectedListener(OnMultiPickerOneWheelSelectedListener onMultiPickerOneWheelSelectedListener) {
        this.multiPicker.setOnMultiPickerOneWheelSelectedListener(onMultiPickerOneWheelSelectedListener);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public void setOnWheelListener(OnWheelListener onWheelListener) {
        this.multiPicker.setOnWheelListener(onWheelListener);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.model.CustomPicker
    public void setPickerStyle(PickerStyleConfig pickerStyleConfig) {
        this.multiPicker.setPickerStyle(pickerStyleConfig);
    }

    public List<AddressInfo> addHeadIfExist(List<AddressInfo> list) {
        if (this.mHeads != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.mHeads);
            if (list != null) {
                arrayList.addAll(list);
            }
            return arrayList;
        }
        return list;
    }

    public void setSelectedRegionItem(String[] strArr) {
        this.mSelectedStrings = new String[this.mLevel.getLevel()];
        for (int i = 0; i < strArr.length; i++) {
            String[] strArr2 = this.mSelectedStrings;
            if (i < strArr2.length) {
                strArr2[i] = strArr[i];
            } else {
                return;
            }
        }
    }

    public void setWheelHead(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mHeads = new AddressInfo(str, "", "");
            for (int i = 0; i < this.mLevel.getLevel(); i++) {
                this.mSelectedAddress[i] = new AddressInfo(str, "", "");
            }
        }
    }

    public RegionPicker(Activity activity, RegionOptions.RegionLevel regionLevel) {
        this.mActivity = activity;
        this.multiPicker = ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).createMultiPicker(activity);
        this.mLevel = regionLevel;
        this.mSelectedAddress = new AddressInfo[regionLevel.getLevel()];
        int i = 0;
        while (true) {
            AddressInfo[] addressInfoArr = this.mSelectedAddress;
            if (i >= addressInfoArr.length) {
                break;
            }
            addressInfoArr[i] = new AddressInfo("", "", "");
            i++;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.mLevel.getLevel(); i2++) {
            arrayList.add(new ArrayList());
        }
        setItems(arrayList);
        setOnMultiPickerOneWheelSelectedListener(new OnMultiPickerOneWheelSelectedListener() { // from class: com.tt.miniapp.component.nativeview.picker.wheel.RegionPicker.1
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.OnMultiPickerOneWheelSelectedListener
            public void onOneWheelSelected(IWheelView iWheelView, int i3) {
                int iIntValue = ((Integer) iWheelView.getTag()).intValue();
                RegionPicker regionPicker = RegionPicker.this;
                if (i3 == regionPicker.mLastIndex && iIntValue == regionPicker.mLastColumn) {
                    return;
                }
                regionPicker.mLastColumn = iIntValue;
                regionPicker.mLastIndex = i3;
                if (i3 == 0 && regionPicker.mHeads != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(RegionPicker.this.mHeads);
                    for (int i4 = iIntValue; i4 < RegionPicker.this.mLevel.getLevel(); i4++) {
                        RegionPicker regionPicker2 = RegionPicker.this;
                        regionPicker2.mSelectedAddress[i4] = regionPicker2.mHeads;
                        if (i4 > iIntValue) {
                            regionPicker2.updateMultiPickerView(i4, arrayList2, 0);
                        }
                    }
                    return;
                }
                LoadAddressTask loadAddressTask = new LoadAddressTask(RegionPicker.this.mActivity, RegionPicker.this);
                synchronized (RegionPicker.this.getItems()) {
                    List list = RegionPicker.this.getItems().get(iIntValue);
                    if (!list.isEmpty() && list.size() >= i3) {
                        AddressInfo addressInfo = (AddressInfo) list.get(i3);
                        while (iIntValue < RegionPicker.this.mLevel.getLevel()) {
                            RegionPicker regionPicker3 = RegionPicker.this;
                            regionPicker3.mSelectedAddress[iIntValue] = addressInfo;
                            iIntValue++;
                            if (iIntValue < regionPicker3.mLevel.getLevel()) {
                                RegionPicker.this.getWheelViews().get(iIntValue).setSelectedIndex(0);
                                List<AddressInfo> listAddHeadIfExist = RegionPicker.this.addHeadIfExist(loadAddressTask.loadDivisionFromCache(addressInfo.getAddrHashCode()));
                                addressInfo = listAddHeadIfExist.get(0);
                                RegionPicker.this.updateMultiPickerView(iIntValue, listAddHeadIfExist, 0);
                            }
                        }
                    }
                }
            }
        });
    }

    @Override // com.tt.miniapp.address.LoadAddressTask.LoadCallBack
    public void onLoaded(String str, List<AddressInfo> list, int i) {
        updateMultiPickerView(i, list, 0);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IMultiPicker
    public void updateMultiPickerView(int i, List list, int i2) {
        this.multiPicker.updateMultiPickerView(i, list, i2);
    }

    private void loadItem(int i, int i2, int i3) {
        final LoadAddressTask loadAddressTask = new LoadAddressTask(this.mActivity, new AnonymousClass2(i, i2, i3));
        OfflineZipManager.INSTANCE.loadOfflineResource(this.mActivity, "address", "micro_app", new OnOfflineResourceCheckAvailableListener() { // from class: com.tt.miniapp.component.nativeview.picker.wheel.RegionPicker.3
            @Override // com.tt.miniapp.offlinezip.OnOfflineResourceCheckAvailableListener
            public void onComplete(boolean z) {
                AsyncTaskHook.execute(loadAddressTask, "province");
            }
        });
    }

    /* renamed from: com.tt.miniapp.component.nativeview.picker.wheel.RegionPicker$2, reason: invalid class name */
    public class AnonymousClass2 implements LoadAddressTask.LoadCallBack {
        public final /* synthetic */ int val$city;
        public final /* synthetic */ int val$district;
        public final /* synthetic */ int val$province;

        @Override // com.tt.miniapp.address.LoadAddressTask.LoadCallBack
        public void onLoaded(String str, List<AddressInfo> list, int i) {
            List<AddressInfo> listAddHeadIfExist = RegionPicker.this.addHeadIfExist(list);
            int i2 = this.val$province;
            int i3 = 0;
            while (true) {
                if (i3 >= listAddHeadIfExist.size() || !RegionPicker.this.hasSelectedProvince()) {
                    break;
                }
                if (listAddHeadIfExist.get(i3).name.equals(RegionPicker.this.mSelectedStrings[0])) {
                    RegionPicker.this.mSelectedAddress[0] = listAddHeadIfExist.get(i3);
                    i2 = i3;
                    break;
                } else {
                    RegionPicker.this.mSelectedAddress[0] = listAddHeadIfExist.get(0);
                    i3++;
                }
            }
            RegionPicker regionPicker = RegionPicker.this;
            AddressInfo addressInfo = regionPicker.mHeads;
            if (addressInfo != null && (addressInfo.name.equals(regionPicker.mSelectedStrings[0]) || RegionPicker.this.mSelectedStrings[0] == null)) {
                RegionPicker regionPicker2 = RegionPicker.this;
                regionPicker2.mSelectedAddress[0] = regionPicker2.mHeads;
                i2 = 0;
            }
            RegionPicker.this.updateMultiPickerView(0, listAddHeadIfExist, i2);
            if (RegionPicker.this.hasSelectedCity()) {
                LoadAddressTask loadAddressTask = new LoadAddressTask(RegionPicker.this.mActivity, new LoadAddressTask.LoadCallBack() { // from class: com.tt.miniapp.component.nativeview.picker.wheel.RegionPicker.2.1
                    @Override // com.tt.miniapp.address.LoadAddressTask.LoadCallBack
                    public void onLoaded(String str2, List<AddressInfo> list2, int i4) {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        int i5 = anonymousClass2.val$city;
                        List<AddressInfo> listAddHeadIfExist2 = RegionPicker.this.addHeadIfExist(list2);
                        int i6 = 0;
                        while (true) {
                            if (i6 >= listAddHeadIfExist2.size()) {
                                break;
                            }
                            if (listAddHeadIfExist2.get(i6).name.equals(RegionPicker.this.mSelectedStrings[1])) {
                                RegionPicker.this.mSelectedAddress[1] = listAddHeadIfExist2.get(i6);
                                i5 = i6;
                                break;
                            }
                            RegionPicker regionPicker3 = RegionPicker.this;
                            AddressInfo addressInfo2 = regionPicker3.mHeads;
                            if (addressInfo2 != null && addressInfo2.name.equals(regionPicker3.mSelectedStrings[1])) {
                                RegionPicker regionPicker4 = RegionPicker.this;
                                regionPicker4.mSelectedAddress[1] = regionPicker4.mHeads;
                            } else {
                                RegionPicker.this.mSelectedAddress[1] = listAddHeadIfExist2.get(0);
                            }
                            i6++;
                        }
                        RegionPicker regionPicker5 = RegionPicker.this;
                        AddressInfo addressInfo3 = regionPicker5.mHeads;
                        if (addressInfo3 != null && (addressInfo3.name.equals(regionPicker5.mSelectedStrings[1]) || RegionPicker.this.mSelectedStrings[1] == null)) {
                            RegionPicker regionPicker6 = RegionPicker.this;
                            regionPicker6.mSelectedAddress[1] = regionPicker6.mHeads;
                            regionPicker6.updateMultiPickerView(1, listAddHeadIfExist2, 0);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(RegionPicker.this.mHeads);
                            RegionPicker.this.updateMultiPickerView(2, arrayList, 0);
                            return;
                        }
                        RegionPicker.this.updateMultiPickerView(1, listAddHeadIfExist2, i5);
                        if (RegionPicker.this.hasSelectedDistrict()) {
                            LoadAddressTask loadAddressTask2 = new LoadAddressTask(RegionPicker.this.mActivity, new LoadAddressTask.LoadCallBack() { // from class: com.tt.miniapp.component.nativeview.picker.wheel.RegionPicker.2.1.1
                                @Override // com.tt.miniapp.address.LoadAddressTask.LoadCallBack
                                public void onLoaded(String str3, List<AddressInfo> list3, int i7) {
                                    AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                    int i8 = anonymousClass22.val$district;
                                    List<AddressInfo> listAddHeadIfExist3 = RegionPicker.this.addHeadIfExist(list3);
                                    int i9 = 0;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 >= listAddHeadIfExist3.size()) {
                                            break;
                                        }
                                        if (listAddHeadIfExist3.get(i10).name.equals(RegionPicker.this.mSelectedStrings[2])) {
                                            RegionPicker.this.mSelectedAddress[2] = listAddHeadIfExist3.get(i10);
                                            i8 = i10;
                                            break;
                                        }
                                        RegionPicker regionPicker7 = RegionPicker.this;
                                        AddressInfo addressInfo4 = regionPicker7.mHeads;
                                        if (addressInfo4 != null && addressInfo4.name.equals(regionPicker7.mSelectedStrings[2])) {
                                            RegionPicker regionPicker8 = RegionPicker.this;
                                            regionPicker8.mSelectedAddress[2] = regionPicker8.mHeads;
                                        } else {
                                            RegionPicker.this.mSelectedAddress[2] = listAddHeadIfExist3.get(0);
                                        }
                                        i10++;
                                    }
                                    RegionPicker regionPicker9 = RegionPicker.this;
                                    AddressInfo addressInfo5 = regionPicker9.mHeads;
                                    if (addressInfo5 != null && (addressInfo5.name.equals(regionPicker9.mSelectedStrings[2]) || RegionPicker.this.mSelectedStrings[2] == null)) {
                                        RegionPicker regionPicker10 = RegionPicker.this;
                                        regionPicker10.mSelectedAddress[2] = regionPicker10.mHeads;
                                    } else {
                                        i9 = i8;
                                    }
                                    RegionPicker.this.updateMultiPickerView(2, listAddHeadIfExist3, i9);
                                }
                            });
                            if (RegionPicker.this.mHeads != null) {
                                i5--;
                            }
                            AsyncTaskHook.execute(loadAddressTask2, list2.get(i5).getAddrHashCode());
                        }
                    }
                });
                if (RegionPicker.this.mHeads != null && i2 - 1 < 0) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(RegionPicker.this.mHeads);
                    RegionPicker.this.updateMultiPickerView(1, arrayList, 0);
                    RegionPicker.this.updateMultiPickerView(2, arrayList, 0);
                    return;
                }
                AsyncTaskHook.execute(loadAddressTask, list.get(i2).getAddrHashCode());
            }
        }

        public AnonymousClass2(int i, int i2, int i3) {
            this.val$province = i;
            this.val$city = i2;
            this.val$district = i3;
        }
    }
}
