package com.bytedance.ies.mediaprocessors.delegates_jni;

import com.bytedance.ies.mediaprocessors.delegates_jni.MapStrStr;

/* loaded from: classes50.dex */
public class MediaDelegatesJNI {
    public static final native long GroupTaskList_capacity(long j, GroupTaskList groupTaskList);

    public static final native void GroupTaskList_clear(long j, GroupTaskList groupTaskList);

    public static final native void GroupTaskList_doAdd__SWIG_0(long j, GroupTaskList groupTaskList, long j2, IGroupTaskFunc iGroupTaskFunc);

    public static final native void GroupTaskList_doAdd__SWIG_1(long j, GroupTaskList groupTaskList, int i, long j2, IGroupTaskFunc iGroupTaskFunc);

    public static final native long GroupTaskList_doGet(long j, GroupTaskList groupTaskList, int i);

    public static final native long GroupTaskList_doRemove(long j, GroupTaskList groupTaskList, int i);

    public static final native void GroupTaskList_doRemoveRange(long j, GroupTaskList groupTaskList, int i, int i2);

    public static final native long GroupTaskList_doSet(long j, GroupTaskList groupTaskList, int i, long j2, IGroupTaskFunc iGroupTaskFunc);

    public static final native int GroupTaskList_doSize(long j, GroupTaskList groupTaskList);

    public static final native boolean GroupTaskList_isEmpty(long j, GroupTaskList groupTaskList);

    public static final native void GroupTaskList_reserve(long j, GroupTaskList groupTaskList, long j2);

    public static final native void IFileDelegate_change_ownership(IFileDelegate iFileDelegate, long j, boolean z);

    public static final native String IFileDelegate_compress(long j, IFileDelegate iFileDelegate, String str, String str2);

    public static final native void IFileDelegate_director_connect(IFileDelegate iFileDelegate, long j, boolean z, boolean z2);

    public static final native void IFileDelegate_getTosUrl__SWIG_0(long j, IFileDelegate iFileDelegate, String str, long j2, TosCallBack tosCallBack);

    public static final native void IFileDelegate_getTosUrl__SWIG_1(long j, IFileDelegate iFileDelegate, String str);

    public static final native boolean IFileDelegate_isExist(long j, IFileDelegate iFileDelegate, String str);

    public static final native boolean IFileDelegate_unZip(long j, IFileDelegate iFileDelegate, String str, String str2, boolean z);

    public static final native boolean IFileDelegate_writeBase64ToFile(long j, IFileDelegate iFileDelegate, String str, String str2);

    public static final native void IGroupTaskFunc_change_ownership(IGroupTaskFunc iGroupTaskFunc, long j, boolean z);

    public static final native void IGroupTaskFunc_director_connect(IGroupTaskFunc iGroupTaskFunc, long j, boolean z, boolean z2);

    public static final native void IGroupTaskFunc_execute(long j, IGroupTaskFunc iGroupTaskFunc, long j2, VoidVoidFunc voidVoidFunc);

    public static final native void INetworkDelegate_cancel(long j, INetworkDelegate iNetworkDelegate, long j2);

    public static final native void INetworkDelegate_change_ownership(INetworkDelegate iNetworkDelegate, long j, boolean z);

    public static final native void INetworkDelegate_director_connect(INetworkDelegate iNetworkDelegate, long j, boolean z, boolean z2);

    public static final native void INetworkDelegate_request__SWIG_0(long j, INetworkDelegate iNetworkDelegate, long j2, RequestParams requestParams, long j3, RequestCallBack requestCallBack);

    public static final native void INetworkDelegate_request__SWIG_1(long j, INetworkDelegate iNetworkDelegate, long j2, RequestParams requestParams);

    public static final native void IThreadDelegate_cancel(long j, IThreadDelegate iThreadDelegate, long j2);

    public static final native void IThreadDelegate_cancelAll(long j, IThreadDelegate iThreadDelegate);

    public static final native void IThreadDelegate_change_ownership(IThreadDelegate iThreadDelegate, long j, boolean z);

    public static final native long IThreadDelegate_commit(long j, IThreadDelegate iThreadDelegate, long j2, VoidVoidFunc voidVoidFunc);

    public static final native long IThreadDelegate_commitGroupTask__SWIG_0(long j, IThreadDelegate iThreadDelegate, long j2, GroupTaskList groupTaskList, long j3, VoidVoidFunc voidVoidFunc);

    public static final native long IThreadDelegate_commitGroupTask__SWIG_1(long j, IThreadDelegate iThreadDelegate, long j2, GroupTaskList groupTaskList, int i, long j3, VoidVoidFunc voidVoidFunc);

    public static final native void IThreadDelegate_director_connect(IThreadDelegate iThreadDelegate, long j, boolean z, boolean z2);

    public static final native long IThreadDelegate_postDelayed(long j, IThreadDelegate iThreadDelegate, long j2, VoidVoidFunc voidVoidFunc, long j3);

    public static final native String MapStrStr_Iterator_getKey(long j, MapStrStr.Iterator iterator);

    public static final native long MapStrStr_Iterator_getNextUnchecked(long j, MapStrStr.Iterator iterator);

    public static final native String MapStrStr_Iterator_getValue(long j, MapStrStr.Iterator iterator);

    public static final native boolean MapStrStr_Iterator_isNot(long j, MapStrStr.Iterator iterator, long j2, MapStrStr.Iterator iterator2);

    public static final native void MapStrStr_Iterator_setValue(long j, MapStrStr.Iterator iterator, String str);

    public static final native long MapStrStr_begin(long j, MapStrStr mapStrStr);

    public static final native void MapStrStr_clear(long j, MapStrStr mapStrStr);

    public static final native boolean MapStrStr_containsImpl(long j, MapStrStr mapStrStr, String str);

    public static final native long MapStrStr_end(long j, MapStrStr mapStrStr);

    public static final native long MapStrStr_find(long j, MapStrStr mapStrStr, String str);

    public static final native boolean MapStrStr_isEmpty(long j, MapStrStr mapStrStr);

    public static final native void MapStrStr_putUnchecked(long j, MapStrStr mapStrStr, String str, String str2);

    public static final native void MapStrStr_removeUnchecked(long j, MapStrStr mapStrStr, long j2, MapStrStr.Iterator iterator);

    public static final native int MapStrStr_sizeImpl(long j, MapStrStr mapStrStr);

    public static final native void MapVoidFunc_change_ownership(MapVoidFunc mapVoidFunc, long j, boolean z);

    public static final native void MapVoidFunc_director_connect(MapVoidFunc mapVoidFunc, long j, boolean z, boolean z2);

    public static final native long MapVoidFunc_getStringMap(long j, MapVoidFunc mapVoidFunc);

    public static final native long MediaDelegateContainer_getFileDelegate();

    public static final native long MediaDelegateContainer_getInstance();

    public static final native long MediaDelegateContainer_getNetworkDelegate();

    public static final native long MediaDelegateContainer_getThreadDelegate();

    public static final native void MediaDelegateContainer_setFileDelegate(long j, IFileDelegate iFileDelegate);

    public static final native void MediaDelegateContainer_setNetworkDelegate(long j, INetworkDelegate iNetworkDelegate);

    public static final native void MediaDelegateContainer_setThreadDelegate(long j, IThreadDelegate iThreadDelegate);

    public static final native void RequestCallBack_change_ownership(RequestCallBack requestCallBack, long j, boolean z);

    public static final native void RequestCallBack_director_connect(RequestCallBack requestCallBack, long j, boolean z, boolean z2);

    public static final native void RequestCallBack_onResult(long j, RequestCallBack requestCallBack, long j2, ResponseBody responseBody);

    public static final native long RequestMultiFormPartList_capacity(long j, RequestMultiFormPartList requestMultiFormPartList);

    public static final native void RequestMultiFormPartList_clear(long j, RequestMultiFormPartList requestMultiFormPartList);

    public static final native void RequestMultiFormPartList_doAdd__SWIG_0(long j, RequestMultiFormPartList requestMultiFormPartList, long j2, RequestMultiFormPart requestMultiFormPart);

    public static final native void RequestMultiFormPartList_doAdd__SWIG_1(long j, RequestMultiFormPartList requestMultiFormPartList, int i, long j2, RequestMultiFormPart requestMultiFormPart);

    public static final native long RequestMultiFormPartList_doGet(long j, RequestMultiFormPartList requestMultiFormPartList, int i);

    public static final native long RequestMultiFormPartList_doRemove(long j, RequestMultiFormPartList requestMultiFormPartList, int i);

    public static final native void RequestMultiFormPartList_doRemoveRange(long j, RequestMultiFormPartList requestMultiFormPartList, int i, int i2);

    public static final native long RequestMultiFormPartList_doSet(long j, RequestMultiFormPartList requestMultiFormPartList, int i, long j2, RequestMultiFormPart requestMultiFormPart);

    public static final native int RequestMultiFormPartList_doSize(long j, RequestMultiFormPartList requestMultiFormPartList);

    public static final native boolean RequestMultiFormPartList_isEmpty(long j, RequestMultiFormPartList requestMultiFormPartList);

    public static final native void RequestMultiFormPartList_reserve(long j, RequestMultiFormPartList requestMultiFormPartList, long j2);

    public static final native String RequestMultiFormPart_fieldName_get(long j, RequestMultiFormPart requestMultiFormPart);

    public static final native void RequestMultiFormPart_fieldName_set(long j, RequestMultiFormPart requestMultiFormPart, String str);

    public static final native String RequestMultiFormPart_filename_get(long j, RequestMultiFormPart requestMultiFormPart);

    public static final native void RequestMultiFormPart_filename_set(long j, RequestMultiFormPart requestMultiFormPart, String str);

    public static final native String RequestMultiFormPart_path_get(long j, RequestMultiFormPart requestMultiFormPart);

    public static final native void RequestMultiFormPart_path_set(long j, RequestMultiFormPart requestMultiFormPart, String str);

    public static final native long RequestParams_bodySize_get(long j, RequestParams requestParams);

    public static final native void RequestParams_bodySize_set(long j, RequestParams requestParams, long j2);

    public static final native String RequestParams_body_get(long j, RequestParams requestParams);

    public static final native void RequestParams_body_set(long j, RequestParams requestParams, String str);

    public static final native String RequestParams_extra_get(long j, RequestParams requestParams);

    public static final native void RequestParams_extra_set(long j, RequestParams requestParams, String str);

    public static final native long RequestParams_headMap_get(long j, RequestParams requestParams);

    public static final native void RequestParams_headMap_set(long j, RequestParams requestParams, long j2, MapStrStr mapStrStr);

    public static final native int RequestParams_httpType_get(long j, RequestParams requestParams);

    public static final native void RequestParams_httpType_set(long j, RequestParams requestParams, int i);

    public static final native long RequestParams_multiForm_get(long j, RequestParams requestParams);

    public static final native void RequestParams_multiForm_set(long j, RequestParams requestParams, long j2, RequestMultiFormPartList requestMultiFormPartList);

    public static final native long RequestParams_params_get(long j, RequestParams requestParams);

    public static final native void RequestParams_params_set(long j, RequestParams requestParams, long j2, MapStrStr mapStrStr);

    public static final native long RequestParams_requestId_get(long j, RequestParams requestParams);

    public static final native void RequestParams_requestId_set(long j, RequestParams requestParams, long j2);

    public static final native String RequestParams_url_get(long j, RequestParams requestParams);

    public static final native void RequestParams_url_set(long j, RequestParams requestParams, String str);

    public static final native int ResponseBody_errorCode_get(long j, ResponseBody responseBody);

    public static final native void ResponseBody_errorCode_set(long j, ResponseBody responseBody, int i);

    public static final native String ResponseBody_errorMsg_get(long j, ResponseBody responseBody);

    public static final native void ResponseBody_errorMsg_set(long j, ResponseBody responseBody, String str);

    public static final native String ResponseBody_extra_get(long j, ResponseBody responseBody);

    public static final native void ResponseBody_extra_set(long j, ResponseBody responseBody, String str);

    public static final native int ResponseBody_requestAction_get(long j, ResponseBody responseBody);

    public static final native void ResponseBody_requestAction_set(long j, ResponseBody responseBody, int i);

    public static final native String ResponseBody_response_get(long j, ResponseBody responseBody);

    public static final native void ResponseBody_response_set(long j, ResponseBody responseBody, String str);

    public static final native void TosCallBack_change_ownership(TosCallBack tosCallBack, long j, boolean z);

    public static final native void TosCallBack_director_connect(TosCallBack tosCallBack, long j, boolean z, boolean z2);

    public static final native void TosCallBack_onResult(long j, TosCallBack tosCallBack, String str);

    public static final native long VecString_capacity(long j, VecString vecString);

    public static final native void VecString_clear(long j, VecString vecString);

    public static final native void VecString_doAdd__SWIG_0(long j, VecString vecString, String str);

    public static final native void VecString_doAdd__SWIG_1(long j, VecString vecString, int i, String str);

    public static final native String VecString_doGet(long j, VecString vecString, int i);

    public static final native String VecString_doRemove(long j, VecString vecString, int i);

    public static final native void VecString_doRemoveRange(long j, VecString vecString, int i, int i2);

    public static final native String VecString_doSet(long j, VecString vecString, int i, String str);

    public static final native int VecString_doSize(long j, VecString vecString);

    public static final native boolean VecString_isEmpty(long j, VecString vecString);

    public static final native void VecString_reserve(long j, VecString vecString, long j2);

    public static final native void VoidFloatFunc_change_ownership(VoidFloatFunc voidFloatFunc, long j, boolean z);

    public static final native void VoidFloatFunc_director_connect(VoidFloatFunc voidFloatFunc, long j, boolean z, boolean z2);

    public static final native void VoidFloatFunc_execute(long j, VoidFloatFunc voidFloatFunc, float f);

    public static final native void VoidIntFunc_change_ownership(VoidIntFunc voidIntFunc, long j, boolean z);

    public static final native void VoidIntFunc_director_connect(VoidIntFunc voidIntFunc, long j, boolean z, boolean z2);

    public static final native void VoidIntFunc_execute(long j, VoidIntFunc voidIntFunc, int i);

    public static final native void VoidVoidFunc_change_ownership(VoidVoidFunc voidVoidFunc, long j, boolean z);

    public static final native void VoidVoidFunc_director_connect(VoidVoidFunc voidVoidFunc, long j, boolean z, boolean z2);

    public static final native void VoidVoidFunc_execute(long j, VoidVoidFunc voidVoidFunc);

    public static final native void delete_GroupTaskList(long j);

    public static final native void delete_IFileDelegate(long j);

    public static final native void delete_IGroupTaskFunc(long j);

    public static final native void delete_INetworkDelegate(long j);

    public static final native void delete_IThreadDelegate(long j);

    public static final native void delete_MapStrStr(long j);

    public static final native void delete_MapStrStr_Iterator(long j);

    public static final native void delete_MapVoidFunc(long j);

    public static final native void delete_RequestCallBack(long j);

    public static final native void delete_RequestMultiFormPart(long j);

    public static final native void delete_RequestMultiFormPartList(long j);

    public static final native void delete_RequestParams(long j);

    public static final native void delete_ResponseBody(long j);

    public static final native void delete_TosCallBack(long j);

    public static final native void delete_VecString(long j);

    public static final native void delete_VoidFloatFunc(long j);

    public static final native void delete_VoidIntFunc(long j);

    public static final native void delete_VoidVoidFunc(long j);

    public static final native long new_GroupTaskList__SWIG_0();

    public static final native long new_GroupTaskList__SWIG_1(long j, GroupTaskList groupTaskList);

    public static final native long new_GroupTaskList__SWIG_2(int i, long j, IGroupTaskFunc iGroupTaskFunc);

    public static final native long new_IFileDelegate();

    public static final native long new_IGroupTaskFunc();

    public static final native long new_INetworkDelegate();

    public static final native long new_IThreadDelegate();

    public static final native long new_MapStrStr__SWIG_0();

    public static final native long new_MapStrStr__SWIG_1(long j, MapStrStr mapStrStr);

    public static final native long new_MapVoidFunc();

    public static final native long new_RequestCallBack();

    public static final native long new_RequestMultiFormPart();

    public static final native long new_RequestMultiFormPartList__SWIG_0();

    public static final native long new_RequestMultiFormPartList__SWIG_1(long j, RequestMultiFormPartList requestMultiFormPartList);

    public static final native long new_RequestMultiFormPartList__SWIG_2(int i, long j, RequestMultiFormPart requestMultiFormPart);

    public static final native long new_RequestParams();

    public static final native long new_ResponseBody();

    public static final native long new_TosCallBack();

    public static final native long new_VecString__SWIG_0();

    public static final native long new_VecString__SWIG_1(long j, VecString vecString);

    public static final native long new_VecString__SWIG_2(int i, String str);

    public static final native long new_VoidFloatFunc();

    public static final native long new_VoidIntFunc();

    public static final native long new_VoidVoidFunc();

    public static final native void swig_module_init();

    static {
        swig_module_init();
    }

    public static void SwigDirector_IThreadDelegate_cancelAll(IThreadDelegate iThreadDelegate) {
        iThreadDelegate.cancelAll();
    }

    public static void SwigDirector_VoidVoidFunc_execute(VoidVoidFunc voidVoidFunc) {
        voidVoidFunc.execute();
    }

    public static long SwigDirector_MapVoidFunc_getStringMap(MapVoidFunc mapVoidFunc) {
        MapStrStr stringMap = mapVoidFunc.getStringMap();
        if (stringMap == null) {
            return 0L;
        }
        return stringMap.a;
    }

    public static void SwigDirector_IFileDelegate_getTosUrl__SWIG_1(IFileDelegate iFileDelegate, String str) {
        iFileDelegate.getTosUrl(str);
    }

    public static void SwigDirector_INetworkDelegate_cancel(INetworkDelegate iNetworkDelegate, long j) {
        iNetworkDelegate.cancel(j);
    }

    public static void SwigDirector_IThreadDelegate_cancel(IThreadDelegate iThreadDelegate, long j) {
        iThreadDelegate.cancel(j);
    }

    public static void SwigDirector_TosCallBack_onResult(TosCallBack tosCallBack, String str) {
        tosCallBack.onResult(str);
    }

    public static void SwigDirector_VoidFloatFunc_execute(VoidFloatFunc voidFloatFunc, float f) {
        voidFloatFunc.execute(f);
    }

    public static boolean SwigDirector_IFileDelegate_isExist(IFileDelegate iFileDelegate, String str) {
        return iFileDelegate.isExist(str);
    }

    public static void SwigDirector_VoidIntFunc_execute(VoidIntFunc voidIntFunc, int i) {
        VoidIntFunc_execute(voidIntFunc.LIZ, voidIntFunc, i);
    }

    public static void SwigDirector_IGroupTaskFunc_execute(IGroupTaskFunc iGroupTaskFunc, long j) {
        VoidVoidFunc voidVoidFunc;
        if (j == 0) {
            voidVoidFunc = null;
        } else {
            voidVoidFunc = new VoidVoidFunc(j, true);
        }
        iGroupTaskFunc.execute(voidVoidFunc);
    }

    public static void SwigDirector_INetworkDelegate_request__SWIG_1(INetworkDelegate iNetworkDelegate, long j) {
        RequestParams requestParams;
        if (j == 0) {
            requestParams = null;
        } else {
            requestParams = new RequestParams(j);
        }
        iNetworkDelegate.request(requestParams);
    }

    public static long SwigDirector_IThreadDelegate_commit(IThreadDelegate iThreadDelegate, long j) {
        VoidVoidFunc voidVoidFunc;
        if (j == 0) {
            voidVoidFunc = null;
        } else {
            voidVoidFunc = new VoidVoidFunc(j, true);
        }
        return iThreadDelegate.commit(voidVoidFunc);
    }

    public static void SwigDirector_RequestCallBack_onResult(RequestCallBack requestCallBack, long j) {
        ResponseBody responseBody;
        if (j == 0) {
            responseBody = null;
        } else {
            responseBody = new ResponseBody(j);
        }
        requestCallBack.onResult(responseBody);
    }

    public static String SwigDirector_IFileDelegate_compress(IFileDelegate iFileDelegate, String str, String str2) {
        return iFileDelegate.compress(str, str2);
    }

    public static boolean SwigDirector_IFileDelegate_writeBase64ToFile(IFileDelegate iFileDelegate, String str, String str2) {
        return iFileDelegate.writeBase64ToFile(str, str2);
    }

    public static void SwigDirector_IFileDelegate_getTosUrl__SWIG_0(IFileDelegate iFileDelegate, String str, long j) {
        TosCallBack tosCallBack;
        if (j == 0) {
            tosCallBack = null;
        } else {
            tosCallBack = new TosCallBack(j, true);
        }
        iFileDelegate.getTosUrl(str, tosCallBack);
    }

    public static void SwigDirector_INetworkDelegate_request__SWIG_0(INetworkDelegate iNetworkDelegate, long j, long j2) {
        RequestParams requestParams;
        RequestCallBack requestCallBack = null;
        if (j == 0) {
            requestParams = null;
        } else {
            requestParams = new RequestParams(j);
        }
        if (j2 != 0) {
            requestCallBack = new RequestCallBack(j2, true);
        }
        iNetworkDelegate.request(requestParams, requestCallBack);
    }

    public static long SwigDirector_IThreadDelegate_commitGroupTask__SWIG_0(IThreadDelegate iThreadDelegate, long j, long j2) {
        VoidVoidFunc voidVoidFunc;
        GroupTaskList groupTaskList = new GroupTaskList(j, false);
        if (j2 == 0) {
            voidVoidFunc = null;
        } else {
            voidVoidFunc = new VoidVoidFunc(j2, true);
        }
        return iThreadDelegate.commitGroupTask(groupTaskList, voidVoidFunc);
    }

    public static long SwigDirector_IThreadDelegate_postDelayed(IThreadDelegate iThreadDelegate, long j, long j2) {
        VoidVoidFunc voidVoidFunc;
        if (j == 0) {
            voidVoidFunc = null;
        } else {
            voidVoidFunc = new VoidVoidFunc(j, true);
        }
        return iThreadDelegate.postDelayed(voidVoidFunc, j2);
    }

    public static boolean SwigDirector_IFileDelegate_unZip(IFileDelegate iFileDelegate, String str, String str2, boolean z) {
        return iFileDelegate.unZip(str, str2, z);
    }

    public static long SwigDirector_IThreadDelegate_commitGroupTask__SWIG_1(IThreadDelegate iThreadDelegate, long j, int i, long j2) {
        VoidVoidFunc voidVoidFunc;
        GroupTaskList groupTaskList = new GroupTaskList(j, false);
        GroupTaskType groupTaskTypeSwigToEnum = GroupTaskType.swigToEnum(i);
        if (j2 == 0) {
            voidVoidFunc = null;
        } else {
            voidVoidFunc = new VoidVoidFunc(j2, true);
        }
        return iThreadDelegate.commitGroupTask(groupTaskList, groupTaskTypeSwigToEnum, voidVoidFunc);
    }
}
